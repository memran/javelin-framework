# AI integration: agents, chat and MCP tools

Javelin treats AI as two separate jobs: **agents that write Javelin code** (docs as the contract, CLI helpers for scaffolding and diagnosis) and **your app as a tool provider** (an MCP server models can call). This tutorial walks through both in a generated app. It assumes `javelin new my-app` (see [Quick Start](../quick-start.md)).

## 1. Let an agent work in your app

Every generated app ships an `AGENTS.md` that points AI agents at the version-matched [Agent Guide](../agent-guide.md) and declares `docs/` the single source of truth. The agent's reading order is fixed: agent guide, architecture, core, starter, then only the module pages the change touches. You do not need to paste framework code into prompts — point the agent at the docs folder.

```bash
javelin ai:install   # writes AI assistant configuration for your repo
```

Verify the agent contract is intact after upgrades: `docs/` is the source, `site/docs/` is generated, and the [CLI Reference](../cli-reference.md) quotes real `--help` output locked by tests.

## 2. Use the CLI AI helpers

```bash
javelin ai:chat                    # interactive chat session against your provider
javelin ai:generate                # scaffold framework artifacts with AI assistance
javelin ai:explain target/diag.txt # explain a stacktrace or diagnostic file
```

`ai:chat` keeps your hands on the keyboard while the model sees your project layout; `ai:explain` is the fastest path from a failing `javelin test` run to a hypothesis — save the output, then ask about that file. Provider, model and key come from the same config file the client below reads (see `ai:install` output).

## 3. Call a model from Java

`io.javelin.support.Ai` is a small OpenAI-compatible chat client: blocking `chat()` and streaming `stream()` over the JDK HTTP client, with no extra dependencies.

```java
Ai.Handle ai = Ai.from(Path.of("config/ai.properties"))
    .model("gpt-4o-mini")
    .system("You are a terse release-notes writer.")
    .timeout(Duration.ofSeconds(30));

Ai.Reply reply = ai.chat("Summarize: idempotency keys prevent double charges.");
System.out.println(reply.text());
```

Stream tokens to a socket or log as they arrive:

```java
Ai.Reply streamed = ai.stream("List three queue backends.",
        token -> System.out.print(token));
```

`config/ai.properties` keys are `provider`, `base_url`, `chat_path`, `model`, `api_key`, `system`, `temperature` and `timeout_seconds`; unset keys simply leave the corresponding default. The client sends `model`, `messages`, `stream` and optional `temperature` to `{baseUrl}{chatPath}` (default `/v1/chat/completions`) with `Authorization: Bearer <api_key>` when set. Non-streaming replies parse `choices[0].message.content` (with `delta`/`text` fallbacks); streaming folds `data:` SSE lines until `[DONE]`.

## 4. Expose your app as MCP tools

Add the module and the provider so an assistant can call *your* code:

```xml
<dependency>
    <groupId>io.github.memran</groupId>
    <artifactId>javelin-mcp</artifactId>
    <version>1.1.0</version>
</dependency>
```

```yaml
# config/app.yaml
mcp:
  enabled: true
  path: /mcp

providers:
  - io.javelin.mcp.McpServiceProvider
```

```bash
javelin build
javelin serve   # http://127.0.0.1:8080
```

The provider binds `McpServer`, registers `POST /mcp`, and ships two read-only built-ins: `app.routes` (method, path, name for every route) and `queue.status` (backend, pending, failed counts when a queue is bound). Try them with curl — plain JSON-RPC over POST:

```bash
curl -X POST http://127.0.0.1:8080/mcp \
  -H 'Content-Type: application/json' \
  -d '{"jsonrpc":"2.0","id":1,"method":"tools/list","params":{}}'

curl -X POST http://127.0.0.1:8080/mcp \
  -H 'Content-Type: application/json' \
  -d '{"jsonrpc":"2.0","id":2,"method":"tools/call","params":{"name":"app.routes","arguments":{}}}'
```

Connect a real client with Streamable HTTP. Example `.mcp.json` for Claude Code:

```json
{
  "mcpServers": {
    "my-app": { "url": "http://127.0.0.1:8080/mcp" }
  }
}
```

## 5. Register a domain tool

Tools are explicit registrations — a name, a description, a JSON-Schema map and a function. Register them where your providers boot, after `McpServiceProvider`:

```java
app.make(McpServer.class).register(new McpTool("orders.lookup",
        "Looks up an order by id.",
        Map.of("type", "object", "properties",
                Map.of("id", Map.of("type", "string"))),
        args -> orders.find(String.valueOf(args.get("id")))));
```

Conventions that keep model callers safe:

- Prefer read-only tools. A tool that mutates state should dispatch a [queued job](../modules/queue.md) and return immediately, or require an [idempotency key](../modules/security.md#idempotencymiddleware) so a model retry cannot double-execute.
- A throwing handler becomes a tool-level error (`isError: true`), never a broken session — but validate arguments yourself and return helpful text.
- In production, do not expose the provider's open route. Register the route yourself behind bearer auth instead of enabling `mcp.enabled`:

```java
McpServer server = app.make(McpServer.class);
app.router().add(Route.post("/mcp", server::handle)
        .middleware(new BearerAuthMiddleware(app.make(ApiTokenResolver.class))));
```

See [MCP Module](../modules/mcp.md) for the protocol subset (`initialize`, `ping`, `tools/list`, `tools/call`), version negotiation and error codes.

## 6. Test it

Server behavior is unit-testable without HTTP: build requests and assert on envelopes.

```java
McpServer server = new McpServer();
server.register(new McpTool("echo", "Echoes text.",
        Map.of("type", "object"), args -> args.get("text")));

Request request = new Request(HttpMethod.POST, "/mcp", Map.of(), Map.of(), Map.of(),
        ("{\"jsonrpc\":\"2.0\",\"id\":1,\"method\":\"tools/call\","
            + "\"params\":{\"name\":\"echo\",\"arguments\":{\"text\":\"hi\"}}}").getBytes(),
        "127.0.0.1");
Response response = server.handle(request);
assertEquals(200, response.status());
```

Cover the handshake (`initialize` negotiates `2025-06-18`), unknown tools (`-32602`), unknown methods (`-32601`), malformed bodies (`-32700`, `id: null`) and notifications (`202`, empty). See [Testing your app](testing.md) for where generated-app tests live.
