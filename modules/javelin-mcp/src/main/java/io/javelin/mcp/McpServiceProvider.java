package io.javelin.mcp;

import io.javelin.core.Application;
import io.javelin.core.Route;
import io.javelin.core.ServiceProvider;
import io.javelin.queue.JobQueue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Exposes an {@link McpServer} at {@code POST mcp.path} (default {@code /mcp}).
 * Disabled unless {@code mcp.enabled} is true: an MCP endpoint lets any
 * connected model invoke your tools, so enable it deliberately and put the
 * route behind bearer auth in production.
 *
 * <pre>{@code
 * mcp:
 *   enabled: true
 *   path: /mcp
 * }</pre>
 *
 * Built-in read-only tools: {@code app.routes} lists routes, and
 * {@code queue.status} reports backend, pending and failed counts when a
 * {@code JobQueue} is bound. Register domain tools on the server:
 *
 * <pre>{@code
 * app.make(McpServer.class).register(new McpTool("orders.lookup",
 *         "Looks up an order by id.",
 *         Map.of("type", "object", "properties",
 *                 Map.of("id", Map.of("type", "string"))),
 *         args -> orders.find(String.valueOf(args.get("id")))));
 * }</pre>
 */
public final class McpServiceProvider implements ServiceProvider {
    @Override
    public void register(Application app) {
        if (!app.config().getBoolean("mcp.enabled").orElse(false)) {
            return;
        }
        McpServer server = new McpServer();
        server.register(new McpTool("app.routes", "Lists the application's routes.",
                Map.of("type", "object", "properties", Map.of()),
                ignored -> {
                    List<Map<String, Object>> routes = new ArrayList<>();
                    for (Route route : app.router().routes()) {
                        Map<String, Object> entry = new LinkedHashMap<>();
                        entry.put("method", route.method().name());
                        entry.put("path", route.path());
                        entry.put("name", route.name().orElse(""));
                        routes.add(entry);
                    }
                    return Map.of("routes", routes);
                }));
        if (app.has(JobQueue.class)) {
            JobQueue queues = app.make(JobQueue.class);
            server.register(new McpTool("queue.status", "Reports queue backend, pending and failed counts.",
                    Map.of("type", "object", "properties", Map.of()),
                    ignored -> Map.of(
                            "backend", queues.getClass().getSimpleName(),
                            "pending", queues.pendingCount(),
                            "failed", queues.failedJobs().size())));
        }
        app.singleton(McpServer.class, () -> server);
    }

    @Override
    public void boot(Application app) {
        if (!app.has(McpServer.class)) {
            return;
        }
        String path = app.config().getString("mcp.path", "/mcp");
        McpServer server = app.make(McpServer.class);
        app.router().add(Route.post(path, server::handle));
    }
}
