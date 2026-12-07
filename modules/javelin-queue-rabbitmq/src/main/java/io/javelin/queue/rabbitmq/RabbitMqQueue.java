package io.javelin.queue.rabbitmq;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.GetResponse;
import io.javelin.core.Json;
import io.javelin.core.queue.Job;
import io.javelin.core.queue.JobHandler;
import io.javelin.core.queue.RetryPolicy;
import io.javelin.queue.JobQueue;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** RabbitMQ adapter. Delayed jobs use a TTL queue with dead-lettering to the main queue. Failed jobs live in a durable queue. */
public final class RabbitMqQueue implements JobQueue {
    private static final String MAIN = "javelin.jobs";
    private static final String DELAY = "javelin.jobs.delay";
    private static final String FAILED = "javelin.jobs.failed";

    private final Connection connection;
    private final Channel channel;
    private final Map<String, Claim> claimedJobs = new java.util.concurrent.ConcurrentHashMap<>();
    private final ScheduledExecutorService leases = Executors.newSingleThreadScheduledExecutor(task -> {
        Thread thread = new Thread(task, "javelin-rabbitmq-lease");
        thread.setDaemon(true);
        return thread;
    });

    public RabbitMqQueue(String uri) {
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setUri(Objects.requireNonNull(uri, "uri"));
            this.connection = factory.newConnection();
            this.channel = connection.createChannel();
            channel.queueDeclare(MAIN, true, false, false, Map.of());
            channel.queueDeclare(DELAY, true, false, false, Map.of(
                    "x-dead-letter-exchange", "",
                    "x-dead-letter-routing-key", MAIN));
            channel.queueDeclare(FAILED, true, false, false, Map.of());
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to connect to RabbitMQ", exception);
        }
    }

    @Override
    public void dispatch(Job job) {
        publish(MAIN, job, null);
    }

    @Override
    public void later(Job job, Duration delay) {
        publish(DELAY, job, String.valueOf(Math.max(1, delay.toMillis())));
    }

    private void publish(String queue, Job job, String expiration) {
        try {
            AMQP.BasicProperties.Builder properties = new AMQP.BasicProperties.Builder()
                    .contentType("application/json");
            if (expiration != null) {
                properties.expiration(expiration);
            }
            channel.basicPublish("", queue, properties.build(),
                    Json.stringify(job).getBytes(StandardCharsets.UTF_8));
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to publish job " + job.subject(), exception);
        }
    }

    @Override
    public Optional<ClaimedJob> claim(String workerId, Duration lease) {
        try {
            GetResponse response = channel.basicGet(MAIN, false);
            if (response == null) {
                return Optional.empty();
            }
            Job job = Json.parse(new String(response.getBody(), StandardCharsets.UTF_8), Job.class);
            long tag = response.getEnvelope().getDeliveryTag();
            String token = String.valueOf(tag);
            claimedJobs.put(token, new Claim(job, tag));
            leases.schedule(() -> expire(token), Math.max(1, lease.toMillis()), TimeUnit.MILLISECONDS);
            return Optional.of(new ClaimedJob(job.id(), job, token));
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to claim job", exception);
        }
    }

    /** Requeues a claimed job when its lease expires before ack or fail. */
    private void expire(String token) {
        Claim expired = claimedJobs.remove(token);
        if (expired == null) {
            return;
        }
        try {
            channel.basicNack(expired.deliveryTag(), false, true);
        } catch (Exception exception) {
            // The channel is already closed; the broker requeues unacked messages.
        }
    }

    @Override
    public void ack(String id, String leaseToken) {
        try {
            Claim claim = claimedJobs.remove(leaseToken);
            long tag = claim == null ? Long.parseLong(leaseToken) : claim.deliveryTag();
            channel.basicAck(tag, false);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to acknowledge job " + id, exception);
        }
    }

    @Override
    public void fail(String id, String leaseToken, String error, Duration retryDelay) {
        Claim claim = claimedJobs.remove(leaseToken);
        Job claimed = claim == null ? null : claim.job();
        try {
            int attempts = claimed == null ? 1 : claimed.attempts() + 1;
            boolean terminal = retryDelay == null || retryDelay.isZero() || retryDelay.isNegative()
                    || attempts >= RetryPolicy.DEFAULT.maxAttempts();
            if (terminal) {
                Job failed = claimed == null
                        ? new Job(id, "failed", Json.stringify(Map.of(
                                "id", id, "error", error == null ? "" : error)), attempts)
                        : claimed.withAttempts(attempts);
                publish(FAILED, failed, null);
            } else {
                Job retry = claimed == null
                        ? new Job(id, "retry", Json.stringify(Map.of("original", id)), attempts)
                        : claimed.withAttempts(attempts);
                publish(DELAY, retry, String.valueOf(Math.max(1, retryDelay.toMillis())));
            }
            long tag = claim == null ? Long.parseLong(leaseToken) : claim.deliveryTag();
            channel.basicAck(tag, false);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to fail job " + id, exception);
        }
    }

    /**
     * Failed jobs live in the durable {@code javelin.jobs.failed} queue, so they
     * survive restarts and are shared by every instance. Reads drain and republish
     * to inspect without losing messages.
     */
    @Override
    public List<Job> failedJobs() {
        try {
            List<Job> jobs = drainFailed();
            for (Job job : jobs) {
                publish(FAILED, job, null);
            }
            return List.copyOf(jobs);
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to list failed jobs", exception);
        }
    }

    @Override
    public void replay(String failedId) {
        Objects.requireNonNull(failedId, "failedId");
        try {
            List<Job> jobs = drainFailed();
            boolean replayed = false;
            for (Job job : jobs) {
                if (!replayed && job.id().equals(failedId)) {
                    dispatch(job.withAttempts(0));
                    replayed = true;
                } else {
                    publish(FAILED, job, null);
                }
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Unable to replay failed job " + failedId, exception);
        }
    }

    private List<Job> drainFailed() throws Exception {
        List<Job> jobs = new ArrayList<>();
        GetResponse response;
        while ((response = channel.basicGet(FAILED, true)) != null) {
            jobs.add(Json.parse(new String(response.getBody(), StandardCharsets.UTF_8), Job.class));
        }
        return jobs;
    }

    @Override
    public long pendingCount() {
        try {
            return channel.queueDeclarePassive(MAIN).getMessageCount();
        } catch (Exception exception) {
            return 0;
        }
    }

    @Override
    public void publish(Job job) {
        dispatch(job);
    }

    @Override
    public void subscribe(String subject, JobHandler handler, RetryPolicy retryPolicy) {
        // Workers consume through JobHandlerRegistry.
    }

    private record Claim(Job job, long deliveryTag) {
    }

    @Override
    public void close() {
        leases.shutdownNow();
        try {
            channel.close();
            connection.close();
        } catch (Exception exception) {
            Thread.currentThread().interrupt();
        }
    }
}
