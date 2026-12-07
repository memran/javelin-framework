package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import io.javelin.core.queue.Job;
import io.javelin.queue.JobQueue;
import picocli.CommandLine;

import java.util.List;

@CommandLine.Command(name = "queue:failed", description = "List failed jobs stored by the configured queue")
public final class QueueFailedCommand extends AbstractCommand {
    public QueueFailedCommand(CommandContext context) {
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
        for (Job job : failed) {
            context.output().line(job.id() + "  " + job.subject() + "  attempts=" + job.attempts());
        }
    }
}
