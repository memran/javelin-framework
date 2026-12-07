package io.javelin.mcp;

import io.javelin.core.Json;
import io.javelin.core.Request;
import io.javelin.core.Response;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * JSON-RPC 2.0 endpoint for the <a href="https://modelcontextprotocol.io">Model
 * Context Protocol</a> (Streamable HTTP, single-message POST).
 *
 * <p>Supported methods: {@code initialize}, {@code ping}, {@code tools/list}
 * and {@code tools/call}. Requests carry {@code {jsonrpc: "2.0", id, method,
 * params}} and get {@code {jsonrpc: "2.0", id, result|error}} back as
 * {@code application/json}. Notifications (messages without an {@code id},
 * such as {@code notifications/initialized}) are accepted with an empty
 * {@code 202}. Unknown methods answer {@code -32601}, bad params
 * {@code -32602}, and unparseable bodies {@code -32700}.
 *
 * <p>Put the route behind bearer auth in production; the server itself does no
 * authentication so read-only and privileged tools share one explicit policy.
 */
public final class McpServer {
    /** Protocol versions this server speaks; the newest is negotiated by default. */
    static final List<String> PROTOCOL_VERSIONS = List.of("2025-06-18", "2024-11-05");
    static final String SERVER_NAME = "javelin-mcp";
    static final String SERVER_VERSION = "1.1.0";

    private final Map<String, McpTool> tools = new ConcurrentHashMap<>();

    /** Registers a tool, replacing any tool with the same name. */
    public void register(McpTool tool) {
        Objects.requireNonNull(tool, "tool");
        tools.put(tool.name(), tool);
    }

    /** Tools in registration order of first registration. */
    public List<McpTool> tools() {
        return List.copyOf(tools.values());
    }

    /** Handles one Streamable HTTP POST: a single JSON-RPC message. */
    public Response handle(Request request) {
        Map<String, Object> message;
        try {
            message = parse(new String(request.body(), StandardCharsets.UTF_8));
        } catch (IllegalArgumentException malformed) {
            return json(error(null, -32700, "Parse error"));
        }
        Object id = message.get("id");
        if (!message.containsKey("id") || id == null) {
            try {
                dispatch(message); // notification: run for side effects, never reply
            } catch (RuntimeException ignored) {
                // Notifications must not produce a response, even on failure.
            }
            return new Response(202, Map.of(), new byte[0]);
        }
        try {
            return json(dispatch(message));
        } catch (IllegalArgumentException badParams) {
            return json(error(id, -32602, "Invalid params"));
        }
    }

    private Map<String, Object> dispatch(Map<String, Object> message) {
        Object id = message.get("id");
        Object method = message.get("method");
        if (!"2.0".equals(message.get("jsonrpc")) || !(method instanceof String name)) {
            return error(id, -32600, "Invalid Request");
        }
        Map<String, Object> params = paramsOf(message.get("params"));
        return switch (name) {
            case "initialize" -> result(id, Map.of(
                    "protocolVersion", negotiate(params.get("protocolVersion")),
                    "capabilities", Map.of("tools", Map.of()),
                    "serverInfo", Map.of("name", SERVER_NAME, "version", SERVER_VERSION)));
            case "ping" -> result(id, Map.of());
            case "tools/list" -> result(id, Map.of("tools", schemas()));
            case "tools/call" -> call(id, params);
            default -> error(id, -32601, "Method not found: " + name);
        };
    }

    private Map<String, Object> call(Object id, Map<String, Object> params) {
        Object name = params.get("name");
        if (!(name instanceof String toolName)) {
            return error(id, -32602, "Missing tool name");
        }
        McpTool tool = tools.get(toolName);
        if (tool == null) {
            return error(id, -32602, "Unknown tool: " + toolName);
        }
        Map<String, Object> arguments = paramsOf(params.get("arguments"));
        try {
            Object outcome = tool.handler().apply(arguments);
            String text = outcome instanceof String string ? string : Json.stringify(outcome);
            return result(id, Map.of("content", List.of(Map.of("type", "text", "text", text))));
        } catch (Exception failure) {
            String detail = failure.getMessage() == null ? "Tool failed" : failure.getMessage();
            return result(id, Map.of(
                    "content", List.of(Map.of("type", "text", "text", detail)),
                    "isError", true));
        }
    }

    private List<Map<String, Object>> schemas() {
        List<McpTool> registered = new ArrayList<>(tools.values());
        registered.sort((left, right) -> left.name().compareTo(right.name()));
        List<Map<String, Object>> schemas = new ArrayList<>();
        for (McpTool tool : registered) {
            Map<String, Object> schema = new LinkedHashMap<>();
            schema.put("name", tool.name());
            schema.put("description", tool.description());
            schema.put("inputSchema", tool.inputSchema());
            schemas.add(schema);
        }
        return schemas;
    }

    private static String negotiate(Object requested) {
        if (requested instanceof String version && PROTOCOL_VERSIONS.contains(version)) {
            return version;
        }
        return PROTOCOL_VERSIONS.get(0);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> parse(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Empty body");
        }
        try {
            Map<String, Object> message = Json.parse(body, Map.class);
            if (message == null) {
                throw new IllegalArgumentException("Not an object");
            }
            return message;
        } catch (RuntimeException malformed) {
            throw new IllegalArgumentException("Malformed JSON", malformed);
        }
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> paramsOf(Object params) {
        if (params == null) {
            return Map.of();
        }
        if (params instanceof Map<?, ?> map) {
            Map<String, Object> copy = new LinkedHashMap<>();
            map.forEach((key, value) -> copy.put(String.valueOf(key), value));
            return copy;
        }
        throw new IllegalArgumentException("Params must be an object");
    }

    private static Map<String, Object> result(Object id, Map<String, Object> result) {
        Map<String, Object> envelope = new LinkedHashMap<>();
        envelope.put("jsonrpc", "2.0");
        envelope.put("id", id);
        envelope.put("result", result);
        return envelope;
    }

    private static Map<String, Object> error(Object id, int code, String message) {
        Map<String, Object> envelope = new LinkedHashMap<>();
        envelope.put("jsonrpc", "2.0");
        envelope.put("id", id);
        envelope.put("error", Map.of("code", code, "message", message));
        return envelope;
    }

    private static Response json(Map<String, Object> envelope) {
        return new Response(200, Map.of("Content-Type", "application/json"),
                Json.stringify(envelope).getBytes(StandardCharsets.UTF_8));
    }
}
