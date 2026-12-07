# MCP Module

Artifact: `io.github.memran:javelin-mcp`

A [Model Context Protocol](https://modelcontextprotocol.io) server that exposes your application as callable tools to AI assistants — over plain JSON-RPC 2.0 on the Streamable HTTP transport (single-message POST). No new dependencies: requests and responses flow through the core `Request`/`Response` and `Json` contracts.

## McpServer

```java
McpServer server = new McpServer();

server.register(new McpTool("orders.lookup",
        "Looks up an order by id.",
        Map.of("type", "object", "properties",
                Map.of("id", Map.of("type", "string"))),
        args -> orders.find(String.valueOf(args.get("id")))));
```

- `server.register(tool)` adds (or replaces) a tool by name. Tools are listed alphabetically by `tools/list`.
- A `McpTool` is `name`, `description`, a JSON-Schema `inputSchema` map and a handler. The handler receives the parsed `arguments` object (empty when the client sent none). A returned `String` is used verbatim; anything else is JSON-encoded.
- A handler that throws becomes a tool-level error (`isError: true`), not a protocol error — one failing tool never breaks the session.
- Supported methods: `initialize`, `ping`, `tools/list`, `tools/call`. Unknown methods answer `-32601`, missing tools or bad params `-32602`, unparseable bodies `-32700`. Notifications (no `id`, e.g. `notifications/initialized`) are accepted with an empty `202`.

```java
Response response = server.handle(request); // mount on any route
```

## McpServiceProvider

Activation is explicit and opt-in: an MCP endpoint lets any connected model invoke your tools, so it stays off unless you enable it.

```yaml
mcp:
  enabled: true
  path: /mcp

providers:
  - io.javelin.mcp.McpServiceProvider
```

| Config key | Default |
|---|---|
| `mcp.enabled` | `false` (no route is registered) |
| `mcp.path` | `/mcp` |

The provider binds `McpServer` as a singleton and registers `POST mcp.path` on boot. Two read-only built-ins are included: `app.routes` lists routes (`method`, `path`, `name`), and `queue.status` reports backend, pending and failed counts when a `JobQueue` is bound. Register domain tools on the server after boot:

```java
app.make(McpServer.class).register(new McpTool("orders.lookup", "...", schema,
        args -> orders.find(String.valueOf(args.get("id")))));
```

## Client setup

Point any Streamable-HTTP-capable client at `http://127.0.0.1:8080/mcp`. Example Claude Code configuration (`.mcp.json`):

```json
{
  "mcpServers": {
    "javelin": { "url": "http://127.0.0.1:8080/mcp" }
  }
}
```

```bash
curl -X POST http://127.0.0.1:8080/mcp \
  -H 'Content-Type: application/json' \
  -d '{"jsonrpc":"2.0","id":1,"method":"tools/list","params":{}}'
```

## Notes

- The server does no authentication: every tool is callable by whoever can reach the route. In production put the route behind bearer auth — see [Security](security.md#revocable-api-tokens) — for example by registering the route yourself with `Route.post(path, server::handle).middleware(new BearerAuthMiddleware(resolver))` instead of enabling the provider's open route.
- `initialize` negotiates `2025-06-18` (falling back to it when the client asks for something unknown) or `2024-11-05`.
- Only single-message POST is supported: no batching, no SSE streams. Queued, long-running work belongs on the [queue](queue.md), with the MCP tool returning immediately after dispatching.
- Pair MCP tools that mutate state with [idempotency keys](security.md#idempotencymiddleware) so a model retrying a call cannot double-execute.
- Unit tests cover the handshake, tool listing and calls, protocol errors and the provider wiring without a server.
