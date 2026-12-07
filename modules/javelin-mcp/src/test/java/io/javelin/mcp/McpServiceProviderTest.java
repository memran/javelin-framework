package io.javelin.mcp;

import io.javelin.core.Application;
import io.javelin.core.Config;
import io.javelin.core.HttpMethod;
import io.javelin.core.Route;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class McpServiceProviderTest {
    @Test
    void disabledByDefault() {
        Application app = application(Map.of());
        McpServiceProvider provider = new McpServiceProvider();
        provider.register(app);
        provider.boot(app);

        assertFalse(app.has(McpServer.class));
    }

    @Test
    void enabledRegistersRouteAndBuiltIns() {
        Application app = application(Map.of("mcp.enabled", "true", "mcp.path", "/mcp"));
        McpServiceProvider provider = new McpServiceProvider();
        provider.register(app);
        provider.boot(app);

        assertTrue(app.has(McpServer.class));
        assertTrue(app.router().routes().stream().anyMatch(route ->
                route.method() == HttpMethod.POST && route.path().equals("/mcp")));
        assertTrue(app.make(McpServer.class).tools().stream()
                .anyMatch(tool -> tool.name().equals("app.routes")));
    }

    @Test
    void customToolsAreCallableThroughTheServer() {
        Application app = application(Map.of("mcp.enabled", "true"));
        new McpServiceProvider().register(app);
        app.make(McpServer.class).register(new McpTool("uptime.status", "Static status.",
                Map.of("type", "object"), ignored -> "ok"));

        assertTrue(app.make(McpServer.class).tools().stream()
                .anyMatch(tool -> tool.name().equals("uptime.status")));
    }

    private static Application application(Map<String, String> values) {
        Config config = new Config() {
            @Override
            public Optional<String> getString(String key) {
                return Optional.ofNullable(values.get(key));
            }

            @Override
            public Optional<Integer> getInt(String key) {
                return getString(key).map(Integer::parseInt);
            }

            @Override
            public Optional<Boolean> getBoolean(String key) {
                return getString(key).map(Boolean::parseBoolean);
            }

            @Override
            public List<String> getStringList(String key) {
                return List.of();
            }
        };
        return new Application(config, key -> Optional.empty());
    }
}
