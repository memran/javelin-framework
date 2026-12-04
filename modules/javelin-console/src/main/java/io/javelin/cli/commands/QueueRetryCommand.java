package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.core.queue.Job;
import io.javelin.queue.JobQueue;
import picocli.CommandLine;

import java.util.List;

@CommandLine.Command(name = "queue:retry", description = "Replay failed jobs from the configured queue")
public final class QueueRetryCommand extends AbstractCommand {
    @CommandLine.Parameters(index = "0", arity = "0..1", description = "Failed job id; omit to replay all")
    String id;

    public QueueRetryCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        if (context.application().isEmpty() || !context.application().get().has(JobQueue.class)) {
            throw new CliException("No queue is configured for this project.",
                    "Add a javelin queue adapter and start the CLI from the project root.");
        }
        JobQueue queue = context.application().get().make(JobQueue.class);
        List<Job> failed = queue.failedJobs();
        if (failed.isEmpty()) {
            context.output().info("No failed jobs are stored by this queue backend.");
            return;
        }
        if (id != null) {
            Job match = failed.stream().filter(job -> job.id().equals(id)).findFirst()
                    .orElseThrow(() -> new CliException("Unknown failed job id: " + id));
            queue.replay(match.id());
            context.output().success("Replayed: " + match.id() + " (" + match.subject() + ")");
            return;
        }
        failed.forEach(job -> queue.replay(job.id()));
        context.output().success("Replayed " + failed.size() + " failed job(s)");
    }
}
