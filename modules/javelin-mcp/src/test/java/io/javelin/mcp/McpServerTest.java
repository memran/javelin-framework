package io.javelin.mcp;

import io.javelin.core.HttpMethod;
import io.javelin.core.Json;
import io.javelin.core.Request;
import io.javelin.core.Response;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class McpServerTest {
    @Test
    void initializeNegotiatesVersions() {
        McpServer server = new McpServer();

        Map<String, Object> supported = body(server, request(1, "initialize",
                Map.of("protocolVersion", "2024-11-05")));
        assertEquals("2024-11-05", result(supported).get("protocolVersion"));

        Map<String, Object> unknown = body(server, request(2, "initialize",
                Map.of("protocolVersion", "1999-01-01")));
        assertEquals("2025-06-18", result(unknown).get("protocolVersion"));

        Map<String, Object> serverInfo = cast(result(supported).get("serverInfo"));
        assertEquals("javelin-mcp", serverInfo.get("name"));
    }

    @Test
    void pingListsAndCallsTools() {
        McpServer server = new McpServer();
        server.register(new McpTool("echo", "Echoes text back.",
                Map.of("type", "object"), args -> args.get("text")));
        server.register(new McpTool("user.count", "Counts users.",
                Map.of("type", "object"), ignored -> Map.of("count", 3)));

        Map<String, Object> pong = body(server, request(1, "ping", Map.of()));
        assertEquals(Map.of(), result(pong));

        Map<String, Object> listed = body(server, request(2, "tools/list", Map.of()));
        List<Map<String, Object>> tools = cast(result(listed).get("tools"));
        assertEquals(List.of("echo", "user.count"),
                tools.stream().map(tool -> tool.get("name")).toList());

        Map<String, Object> echo = body(server, request(3, "tools/call",
                Map.of("name", "echo", "arguments", Map.of("text", "hello"))));
        assertEquals("hello", text(echo));

        Map<String, Object> counted = body(server, request(4, "tools/call",
                Map.of("name", "user.count", "arguments", Map.of())));
        assertTrue(text(counted).contains("3"));
    }

    @Test
    void toolFailureIsAToolErrorNotAProtocolError() {
        McpServer server = new McpServer();
        server.register(new McpTool("broken", "Always fails.",
                Map.of("type", "object"), ignored -> {
                    throw new IllegalStateException("downstream unavailable");
                }));

        Map<String, Object> envelope = body(server, request(1, "tools/call",
                Map.of("name", "broken", "arguments", Map.of())));
        assertTrue(result(envelope).containsKey("isError"));
        assertTrue(text(envelope).contains("downstream unavailable"));
    }

    @Test
    void unknownToolUnknownMethodAndBadParamsAreProtocolErrors() {
        McpServer server = new McpServer();

        assertEquals(-32602, code(body(server, request(1, "tools/call",
                Map.of("name", "nope", "arguments", Map.of())))));
        assertEquals(-32601, code(body(server, request(2, "nope.method", Map.of()))));
        assertEquals(-32602, code(body(server, request(3, "tools/call",
                Map.of("arguments", Map.of())))));
        assertEquals(-32600, code(body(server, raw(4, Map.of("jsonrpc", "1.0", "method", "ping")))));
    }

    @Test
    void malformedBodiesAreParseErrorsAndNotificationsGetNoReply() {
        McpServer server = new McpServer();

        Response malformed = server.handle(post("{nope"));
        assertEquals(200, malformed.status());
        Map<String, Object> envelope = parse(malformed);
        Map<String, Object> failure = cast(envelope.get("error"));
        assertEquals(-32700, failure.get("code"));
        assertTrue(envelope.get("id") == null);

        Response notification = server.handle(post(
                "{\"jsonrpc\":\"2.0\",\"method\":\"notifications/initialized\"}"));
        assertEquals(202, notification.status());
        assertEquals(0, notification.body().length);
    }

    @Test
    void rejectsInvalidToolDefinitions() {
        assertThrows(IllegalArgumentException.class,
                () -> new McpTool(" ", "Blank.", Map.of(), ignored -> "x"));
        assertThrows(NullPointerException.class,
                () -> new McpTool("ok", "Missing handler.", Map.of(), null));
    }

    private static Request request(int id, String method, Map<String, Object> params) {
        Map<String, Object> envelope = new java.util.LinkedHashMap<>();
        envelope.put("jsonrpc", "2.0");
        envelope.put("id", id);
        envelope.put("method", method);
        envelope.put("params", params);
        return post(Json.stringify(envelope));
    }

    private static Request raw(int id, Map<String, Object> envelope) {
        Map<String, Object> full = new java.util.LinkedHashMap<>(envelope);
        full.put("id", id);
        return post(Json.stringify(full));
    }

    private static Request post(String body) {
        return new Request(HttpMethod.POST, "/mcp", Map.of(), Map.of(), Map.of(),
                body.getBytes(StandardCharsets.UTF_8), "127.0.0.1");
    }

    private static Map<String, Object> body(McpServer server, Request request) {
        Response response = server.handle(request);
        assertEquals(200, response.status());
        return parse(response);
    }

    private static Map<String, Object> parse(Response response) {
        return cast(Json.parse(new String(response.body(), StandardCharsets.UTF_8), Map.class));
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> result(Map<String, Object> envelope) {
        assertTrue(envelope.get("error") == null, "unexpected error: " + envelope.get("error"));
        return (Map<String, Object>) envelope.get("result");
    }

    @SuppressWarnings("unchecked")
    private static Object code(Map<String, Object> envelope) {
        Map<String, Object> error = cast(envelope.get("error"));
        return error.get("code");
    }

    @SuppressWarnings("unchecked")
    private static String text(Map<String, Object> envelope) {
        Map<String, Object> result = result(envelope);
        List<Map<String, Object>> content = (List<Map<String, Object>>) result.get("content");
        assertEquals(1, content.size());
        assertEquals("text", content.get(0).get("type"));
        return String.valueOf(content.get(0).get("text"));
    }

    @SuppressWarnings("unchecked")
    private static <T> T cast(Object value) {
        return (T) value;
    }
}
