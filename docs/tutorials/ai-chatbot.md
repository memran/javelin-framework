# AI chatbot with an OpenAI-compatible API

Build a browser chatbot in a generated app: a chat page, a JSON endpoint, per-session conversation history, and tests — all against any OpenAI-compatible endpoint (OpenAI itself, a local Ollama/LM Studio server, or a gateway like OpenRouter). It assumes `javelin new my-app` (see [Quick Start](../quick-start.md)). For client primitives see [AI integration](ai-integration.md); for sessions see [Security](../modules/security.md#cookie-backed-sessions).

## 1. Pick a provider

`Ai` speaks the OpenAI chat-completions dialect (`POST {base_url}{chat_path}` with `model`, `messages`, `stream`), so switching providers is config, not code:

| Provider | `base_url` | `chat_path` | `model` (example) | `api_key` |
|---|---|---|---|---|
| OpenAI | `https://api.openai.com` | `/v1/chat/completions` | `gpt-4o-mini` | your key |
| Ollama (local) | `http://localhost:11434` | `/v1/chat/completions` | `llama3.1` | leave unset |
| LM Studio (local) | `http://localhost:1234` | `/v1/chat/completions` | loaded model id | leave unset |
| OpenRouter | `https://openrouter.ai/api` | `/v1/chat/completions` | `vendor/model` | your key |

Local servers need no key and no network egress — the fastest way to develop.

## 2. Configure the client

Create `config/ai.properties` (never commit real keys; load them from the environment in production):

```properties
provider=openai-compatible
base_url=http://localhost:11434
chat_path=/v1/chat/completions
model=llama3.1
timeout_seconds=60
```

Unset keys leave their defaults; `api_key` adds `Authorization: Bearer`. For a hosted key, prefer `api_key=${AI_API_KEY:}`-style environment injection over a checked-in secret.

## 3. Add a chat service

`app/services/ChatService.java` keeps the model call and the history policy in one place. History is capped so prompts (and bills) stay bounded:

```java
public final class ChatService {
    private static final int MAX_HISTORY = 20; // last 10 exchanges
    private static final String SYSTEM = "You are a concise support assistant. Answer in two sentences or fewer.";

    private final Ai.Handle ai;

    public ChatService(Ai.Handle ai) {
        this.ai = ai;
    }

    public String reply(List<Ai.Message> history, String message) {
        List<Ai.Message> messages = new ArrayList<>(history);
        messages.add(Ai.Message.user(message));
        return ai.chat(messages).text();
    }

    public List<Ai.Message> trim(List<Ai.Message> history) {
        return history.size() <= MAX_HISTORY
                ? history
                : history.subList(history.size() - MAX_HISTORY, history.size());
    }
}
```

Bind it in your provider next to the other singletons:

```java
Ai.Handle ai = Ai.from(Path.of("config/ai.properties"))
        .system("You are a concise support assistant.")
        .temperature(0.3)
        .timeout(Duration.ofSeconds(60));
app.singleton(ChatService.class, () -> new ChatService(ai));
```

## 4. Add the routes

Enable sessions (`SessionServiceProvider`, see [Security](../modules/security.md#cookie-backed-sessions)) so each browser keeps its own history, then register the page and the JSON endpoint:

```java
router.get("/chat", request -> {
    List<Map<String, String>> history = history(request);
    return View.render("chat", Map.of("history", history));
});

router.post("/api/chat", request -> {
    String message = String.valueOf(request.json(Map.class).get("message"));
    Validation.of(Input.from(Map.of("message", message)))
            .required("message")
            .maxLength("message", 2000)
            .validate(); // 422 on failure

    List<Ai.Message> history = messages(request);
    String reply;
    try {
        reply = app.make(ChatService.class).reply(history, message);
    } catch (IllegalStateException exception) {
        return Response.json(Map.of("error", "The assistant is unavailable. Try again."), 502);
    }
    history.add(Ai.Message.user(message));
    history.add(Ai.Message.assistant(reply));
    save(request, app.make(ChatService.class).trim(history));

    return Response.json(Map.of("reply", reply));
});

router.post("/api/chat/clear", request -> {
    request.session().ifPresent(session -> session.remove("chat.history"));
    return Response.noContent();
});
```

History lives in the session as plain maps (serializable across store backends):

```java
private static List<Ai.Message> messages(Request request) {
    List<Ai.Message> out = new ArrayList<>();
    for (Map<String, String> entry : history(request)) {
        if ("user".equals(entry.get("role"))) out.add(Ai.Message.user(entry.get("content")));
        if ("assistant".equals(entry.get("role"))) out.add(Ai.Message.assistant(entry.get("content")));
    }
    return out;
}

@SuppressWarnings("unchecked")
private static List<Map<String, String>> history(Request request) {
    Object stored = request.session().map(s -> s.get("chat.history")).orElse(null);
    return stored instanceof List<?> list ? (List<Map<String, String>>) list : new ArrayList<>();
}

private static void save(Request request, List<Ai.Message> history) {
    List<Map<String, String>> stored = history.stream()
            .map(m -> Map.of("role", m.role(), "content", m.content()))
            .collect(Collectors.toCollection(ArrayList::new));
    request.session().ifPresent(session -> session.put("chat.history", stored));
}
```

If `CsrfServiceProvider` is registered, browser `fetch` calls must send the `X-CSRF-Token` header from the `GET /chat` response — without it the POST returns 403.

## 5. Add the page

`views/chat.peb` (or any template dir your app uses) — no frontend build step, just `fetch`:

```html
<main id="log"></main>
<form id="ask">
  <input id="message" name="message" maxlength="2000" autocomplete="off" placeholder="Ask something…">
  <button>Send</button>
</form>
<script>
const log = document.getElementById("log");
document.getElementById("ask").addEventListener("submit", async (e) => {
  e.preventDefault();
  const input = document.getElementById("message");
  const message = input.value.trim();
  if (!message) return;
  log.insertAdjacentHTML("beforeend", `<p><strong>You:</strong> ${message}</p>`);
  input.value = "";
  const res = await fetch("/api/chat", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ message })
  });
  const data = await res.json();
  log.insertAdjacentHTML("beforeend",
    `<p><strong>Bot:</strong> ${res.ok ? data.reply : "Error: " + (data.error ?? res.status)}</p>`);
});
</script>
```

Escape user content before inserting it into the DOM in a real app (the snippet above keeps the framework side focused; use `textContent` or a sanitizer client-side).

## 6. Guardrails that matter

- **History cap** (`MAX_HISTORY`) bounds every request's token usage; without it a long session gets slower and pricier on every turn.
- **Timeout** (`timeout_seconds`) fails fast when the provider stalls; the route translates that into a 502 instead of hanging the browser.
- **Low temperature** for support-style bots keeps answers deterministic; raise it for creative ones.
- **Never log prompts or completions by default** — chat text is user data. If you need transcripts, store them behind your normal data-retention policy, not in app logs.

## 7. Test it

The service test needs no network — `Ai.fake` serves canned replies in order:

```java
@Test
void chatServiceSendsHistoryPlusNewMessage() {
    ChatService chat = new ChatService(Ai.fake("Hi there!"));

    String reply = chat.reply(List.of(Ai.Message.user("Hello")), "Who are you?"));

    assertEquals("Hi there!", reply);
}

@Test
void chatHistoryIsTrimmedToTheCap() {
    ChatService chat = new ChatService(Ai.fake("ok"));
    List<Ai.Message> long_ = new ArrayList<>();
    for (int i = 0; i < 30; i++) long_.add(Ai.Message.user("m" + i));

    assertEquals(20, chat.trim(long_).size());
}
```

For the route, test validation in-process (over-long input → 422) following [Testing your app](testing.md), and cover the provider-unavailable path by binding a fake that throws. Ship it behind your normal `javelin test` run before exposing the page.
