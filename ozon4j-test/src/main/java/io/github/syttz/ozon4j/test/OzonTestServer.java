package io.github.syttz.ozon4j.test;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.http.HttpClientKind;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 一个假的 Ozon 服务器，用于在单元测试里模拟接口响应。
 *
 * <p>基于 JDK 自带 {@code com.sun.net.httpserver.HttpServer}，<b>零第三方依赖</b>，
 * 不引入 OkHttp / MockWebServer（从而不引入 kotlin-stdlib）。</p>
 *
 * <pre>
 * try (OzonTestServer server = OzonTestServer.start()) {
 *     server.on("/v1/seller/info", 200, "{\"company\":{\"name\":\"ACME\"}}");
 *
 *     OzonClient client = server.client();
 *     assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());
 *
 *     // 断言发了什么请求
 *     OzonTestServer.RecordedRequest req = server.lastRequest();
 *     assertEquals("/v1/seller/info", req.path());
 *     assertEquals("my-client-id", req.header("Client-Id"));
 * }
 * </pre>
 *
 * <p>未预置的路径返回 404 + Ozon 风格错误体，便于发现遗漏的桩。</p>
 */
public final class OzonTestServer implements AutoCloseable {

    /** 只绑定回环地址，避免暴露到局域网。 */
    private static final String LOOPBACK = "127.0.0.1";

    private final HttpServer server;
    /** 路径 -> 待消费响应队列。 */
    private final Map<String, Deque<OzonStub>> stubs = new ConcurrentHashMap<>();
    private final List<RecordedRequest> requests = new CopyOnWriteArrayList<>();

    private OzonTestServer(int port) throws IOException {
        try {
            this.server = HttpServer.create(new InetSocketAddress(LOOPBACK, port), 0);
        } catch (java.net.BindException e) {
            // 固定端口被占用时给出可定位的错误，而不是裸 BindException
            throw new IOException("端口 " + port + " 已被占用，无法启动 OzonTestServer。"
                    + "可改用 start() 让系统分配随机端口，或换一个端口", e);
        }
        this.server.setExecutor(java.util.concurrent.Executors.newCachedThreadPool(r -> {
            Thread t = new Thread(r, "ozon4j-test-server");
            t.setDaemon(true);
            return t;
        }));
        this.server.createContext("/", this::handle);
        this.server.start();
    }

    /**
     * 启动一个假服务器，端口由系统分配（推荐）。
     *
     * <p>随机端口可以避免测试并行执行时互相抢端口，也避免与本机已有服务冲突。
     * 后续通过 {@link #baseUrl()} 获取实际地址。</p>
     */
    public static OzonTestServer start() throws IOException {
        return new OzonTestServer(0);
    }

    /**
     * 启动一个假服务器并<b>固定端口</b>。
     *
     * <p>适用于被测代码里写死了 {@code http://127.0.0.1:18080} 之类地址的场景。
     * 注意固定端口无法并行安全，端口被占用时抛 {@link IOException} 并说明原因。</p>
     *
     * @param port 监听端口，1~65535；传 0 等价于 {@link #start()}
     */
    public static OzonTestServer start(int port) throws IOException {
        if (port < 0 || port > 65535) {
            throw new IllegalArgumentException("端口必须在 0~65535 之间：" + port);
        }
        return new OzonTestServer(port);
    }

    /** 固定端口是否可用（用于测试前检测，避免占用后才知道失败）。 */
    public static boolean isPortAvailable(int port) {
        try (java.net.ServerSocket ignored = new java.net.ServerSocket()) {
            ignored.setReuseAddress(true);
            ignored.bind(new InetSocketAddress(LOOPBACK, port));
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // ------------------------------------------------------------------ 预置响应

    /** 为某个路径预置一条响应。 */
    public OzonTestServer on(String path, OzonStub stub) {
        stubs.computeIfAbsent(normalize(path), k -> new ArrayDeque<>()).add(stub);
        return this;
    }

    /** 为某个路径预置一条 JSON 响应。 */
    public OzonTestServer on(String path, int status, String json) {
        return on(path, OzonStub.json(status, json));
    }

    /** 为某个路径预置"依次返回的多条响应"，用于测试重试。 */
    public OzonTestServer on(String path, OzonStub... sequence) {
        for (OzonStub stub : sequence) {
            on(path, stub);
        }
        return this;
    }

    /** 清空所有预置与已记录请求。 */
    public void reset() {
        stubs.clear();
        requests.clear();
    }

    // ------------------------------------------------------------------ 断言用的记录

    /** 最近一次收到的请求；没有时为 null。 */
    public RecordedRequest lastRequest() {
        return requests.isEmpty() ? null : requests.get(requests.size() - 1);
    }

    /** 收到的全部请求（按顺序）。 */
    public List<RecordedRequest> getRequests() {
        return List.copyOf(requests);
    }

    /** 某个路径被请求的次数。 */
    public int requestCount(String path) {
        String normalized = normalize(path);
        int count = 0;
        for (RecordedRequest r : requests) {
            if (normalized.equals(r.path())) {
                count++;
            }
        }
        return count;
    }

    // ------------------------------------------------------------------ 创建 client

    /** 创建一个指向本服务器的 client（使用默认 HTTP 实现）。 */
    public OzonClient client() {
        return client("test-client-id", "test-api-key");
    }

    public OzonClient client(String clientId, String apiKey) {
        return client(OzonClientConfig.builder()
                .baseUrl(baseUrl())
                .clientId(clientId)
                .apiKey(apiKey)
                .maxRetries(0)
                .retryBaseMillis(0)
                .build());
    }

    public OzonClient client(HttpClientKind kind) {
        return client(OzonClientConfig.builder()
                .baseUrl(baseUrl()).clientId("c").apiKey("k")
                .httpClientKind(kind).retryBaseMillis(0).build());
    }

    public OzonClient client(OzonClientConfig config) {
        return new OzonClientImpl(config);
    }

    /** 服务器根地址，例如 {@code http://127.0.0.1:54321}。 */
    public String baseUrl() {
        return "http://" + LOOPBACK + ":" + server.getAddress().getPort();
    }

    /** 监听端口。 */
    public int port() {
        return server.getAddress().getPort();
    }

    @Override
    public void close() {
        server.stop(0);
    }

    // ------------------------------------------------------------------ 处理请求

    private void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        byte[] body;
        try (InputStream in = exchange.getRequestBody()) {
            body = in.readAllBytes();
        }
        requests.add(new RecordedRequest(
                exchange.getRequestMethod(),
                path,
                new String(body, StandardCharsets.UTF_8),
                exchange.getRequestHeaders()));

        OzonStub stub = nextStub(path);
        if (stub == null) {
            // 未预置：返回一个明确的 404 + Ozon 错误体，帮助定位漏掉的桩
            respond(exchange, 404, OzonResponses.notFound(path), "application/json");
            return;
        }
        respond(exchange, stub.getStatus(), stub.getBody(), stub.getContentType());
    }

    private OzonStub nextStub(String path) {
        Deque<OzonStub> queue = stubs.get(normalize(path));
        if (queue == null) {
            return null;
        }
        // 队列里还有就消费；消费完保留最后一条，方便"反复调用同一接口"的测试
        return queue.size() > 1 ? queue.poll() : queue.peek();
    }

    private static void respond(HttpExchange exchange, int status, String body, String contentType) throws IOException {
        byte[] bytes = body == null ? new byte[0] : body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private static String normalize(String path) {
        return path.startsWith("/") ? path : "/" + path;
    }

    /**
     * 一条收到的请求。
     *
     * @param method  请求方法
     * @param path    路径
     * @param body    请求体（UTF-8）
     * @param headers 请求头（大小写不敏感）
     */
    public record RecordedRequest(String method, String path, String body, Map<String, List<String>> headers) {

        /** 取某个请求头的第一个值；不存在返回 null。大小写不敏感。 */
        public String header(String name) {
            for (var entry : headers.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(name) && !entry.getValue().isEmpty()) {
                    return entry.getValue().get(0);
                }
            }
            return null;
        }

        @Override
        public String toString() {
            return method + " " + path + " " + body;
        }
    }
}
