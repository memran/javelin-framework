package io.javelin.cli.commands;

import io.javelin.cli.AbstractCommand;
import io.javelin.cli.CliException;
import io.javelin.cli.CommandContext;
import picocli.CommandLine;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Reports newer CLI releases; replacement is performed by the verified installers. */
@CommandLine.Command(name = "update", description = "Check whether a newer Javelin CLI is available")
public final class UpdateCommand extends AbstractCommand {
    static final String RELEASES_API = "https://api.github.com/repos/memran/javelin-framework/releases/latest";
    private static final Pattern TAG = Pattern.compile("\"tag_name\"\\s*:\\s*\"([^\"]+)\"");
    private static final String POSIX_INSTALL =
            "curl -fsSL https://memran.github.io/javelin-framework/install.sh | sh";
    private static final String WINDOWS_INSTALL =
            "irm https://memran.github.io/javelin-framework/install.ps1 | iex";

    @CommandLine.Option(names = "--tag", description = "Compare against a specific release tag")
    String tag;

    public UpdateCommand(CommandContext context) {
        super(context);
    }

    @Override
    public void run() {
        String latest = tag == null || tag.isBlank() ? fetchLatest() : tag.trim();
        String current = VersionCommand.version().replace("Javelin CLI ", "");
        context.output().line("Current: " + current);
        context.output().line("Latest:  " + latest);
        if (normalize(latest).equals(normalize(current))) {
            context.output().success("CLI is up to date.");
            return;
        }
        context.output().info("Update with the verified installer:");
        context.output().info("  Linux/macOS: " + POSIX_INSTALL);
        context.output().info("  Windows:     " + WINDOWS_INSTALL);
        context.output().info("Or pin a release with JAVELIN_VERSION=" + latest + " on the installer.");
    }

    public static String parseLatest(String json) {
        Matcher matcher = TAG.matcher(json);
        return matcher.find() ? matcher.group(1) : "";
    }

    private String fetchLatest() {
        HttpRequest request = HttpRequest.newBuilder(URI.create(RELEASES_API))
                .timeout(Duration.ofSeconds(15))
                .header("User-Agent", "javelin-cli")
                .header("Accept", "application/vnd.github+json")
                .GET()
                .build();
        try {
            HttpResponse<String> response = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(5))
                    .build()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new CliException("Release lookup failed with HTTP " + response.statusCode(),
                        "Use javelin update --tag vX.Y.Z or set JAVELIN_VERSION.");
            }
            String latest = parseLatest(response.body());
            if (latest.isBlank()) {
                throw new CliException("Release response did not include a tag_name.",
                        "Use javelin update --tag vX.Y.Z.");
            }
            return latest;
        } catch (IOException exception) {
            throw new CliException("Unable to reach the GitHub releases API.",
                    "Check your connection or use javelin update --tag vX.Y.Z.");
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new CliException("Release lookup interrupted.");
        }
    }

    private String normalize(String value) {
        return value.startsWith("v") ? value.substring(1) : value;
    }
}
