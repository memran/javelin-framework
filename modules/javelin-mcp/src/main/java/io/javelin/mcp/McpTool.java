package io.javelin.mcp;

import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/**
 * A single MCP tool: a named operation with a JSON-Schema input and a handler.
 *
 * <p>The handler receives the parsed {@code arguments} object (empty when the
 * client sent none) and returns the result: a {@code String} is used verbatim,
 * anything else is JSON-encoded. A thrown exception becomes a tool-level error
 * ({@code isError: true}), not a protocol error, so one failing tool never
 * breaks the session.
 */
public record McpTool(String name, String description, Map<String, Object> inputSchema,
        Function<Map<String, Object>, Object> handler) {
    public McpTool {
        Objects.requireNonNull(name, "name");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        Objects.requireNonNull(description, "description");
        inputSchema = inputSchema == null ? Map.of("type", "object") : Map.copyOf(inputSchema);
        Objects.requireNonNull(handler, "handler");
    }
}
