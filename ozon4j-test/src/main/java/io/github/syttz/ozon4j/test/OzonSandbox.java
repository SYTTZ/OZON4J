package io.github.syttz.ozon4j.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.http.HttpClientKind;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 连接 Ozon <b>沙箱环境</b>的客户端，用于真实接口的集成测试。
 *
 * <p>与 {@link OzonTestServer}（进程内假服务器，确定性测试）互补：
 * 这里连的是真实 Ozon，验证「SDK 与服务端是否兼容」。</p>
 *
 * <h2>凭据配置</h2>
 *
 * <p><b>⚠️ 绝不要把凭据写进代码或提交到仓库。</b>泄露后请立刻到 Ozon 卖家后台重置。</p>
 *
 * <p><b>推荐：本地 {@code sandbox.properties}</b>（已在 .gitignore 中）</p>
 * <p>项目根目录创建该文件：</p>
 * <pre>
 * client.id=your-client-id
 * client.secret=your-client-secret
 * </pre>
 * <p>然后直接 {@code OzonSandbox.open()}，无需任何环境变量。</p>
 *
 * <p><b>CI：环境变量</b></p>
 * <pre>
 * export OZON_SANDBOX_CLIENT_ID=...     # 从 CI secrets 注入
 * export OZON_SANDBOX_CLIENT_SECRET=...
 * </pre>
 *
 * <p>{@link #withCredentials} 也可用，但只应从配置中心 / 密钥管理服务读取后传入，
 * <b>不要在调用处写死字面量</b>。</p>
 *
 * <h2>已知限制</h2>
 * Ozon 沙箱前置了人机校验（{@code __rr}）：非浏览器客户端可能收到 307 而非 API 响应。
 * 此时本类会抛出带说明的 {@link IllegalStateException}。
 */
public final class OzonSandbox implements AutoCloseable {

    /** 沙箱 API 地址。 */
    public static final String DEFAULT_BASE_URL = "https://api-seller-sandbox.ozon.ru";

    /** 本地配置文件名（放在项目根目录，已在 .gitignore 中）。 */
    public static final String CONFIG_FILE = "sandbox.properties";

    /** 环境变量：Client ID。 */
    public static final String ENV_CLIENT_ID = "OZON_SANDBOX_CLIENT_ID";
    /** 环境变量：Client Secret。 */
    public static final String ENV_CLIENT_SECRET = "OZON_SANDBOX_CLIENT_SECRET";
    /** 环境变量：覆盖沙箱地址（可选）。 */
    public static final String ENV_BASE_URL = "OZON_SANDBOX_BASE_URL";

    private final String baseUrl;
    private final String accessToken;
    private final OzonClient client;

    private OzonSandbox(String baseUrl, String accessToken, HttpClientKind kind) {
        this.baseUrl = baseUrl;
        this.accessToken = accessToken;
        this.client = new OzonClientImpl(OzonClientConfig.builder()
                .baseUrl(baseUrl)
                .accessToken(accessToken)
                .httpClientKind(kind)
                .maxRetries(1)
                .build());
    }

    /** 沙箱地址。 */
    public String baseUrl() {
        return baseUrl;
    }

    /** 已获取的 Bearer 令牌（请勿打印到日志）。 */
    String accessToken() {
        return accessToken;
    }

    /** 指向沙箱的 OzonClient（已配置好 baseUrl 与鉴权）。 */
    public OzonClient client() {
        return client;
    }

    // ------------------------------------------------------------------ 构造

    /** 直接给凭据（最直接的方式，适合本地调试）。 */
    public static OzonSandbox withCredentials(String clientId, String clientSecret) throws IOException {
        return withCredentials(clientId, clientSecret, DEFAULT_BASE_URL, HttpClientKind.JDK_HTTP);
    }

    /** 直接给凭据 + 沙箱地址。 */
    public static OzonSandbox withCredentials(String clientId, String clientSecret, String baseUrl)
            throws IOException {
        return withCredentials(clientId, clientSecret, baseUrl, HttpClientKind.JDK_HTTP);
    }

    /** 直接给凭据 + 沙箱地址 + HTTP 实现。 */
    public static OzonSandbox withCredentials(String clientId, String clientSecret, String baseUrl,
                                              HttpClientKind kind) throws IOException {
        String token = fetchAccessToken(baseUrl, clientId, clientSecret);
        return new OzonSandbox(trimSlash(baseUrl), token, kind);
    }

    /**
     * 自动从已有配置打开：本地 {@value #CONFIG_FILE} 优先，其次环境变量。
     *
     * <p>两者都没有时抛出带指引的异常，告诉你该配哪个文件。</p>
     */
    public static OzonSandbox open() throws IOException {
        return open(HttpClientKind.JDK_HTTP);
    }

    public static OzonSandbox open(HttpClientKind kind) throws IOException {
        Credentials credentials = loadCredentials().orElseThrow(() -> new IllegalStateException(
                "未找到沙箱凭据。任选一种方式配置：\n"
                        + "  1) 代码里：OzonSandbox.withCredentials(\"clientId\", \"clientSecret\")\n"
                        + "  2) 项目根目录 " + CONFIG_FILE + " 里写：client.id=...  client.secret=...\n"
                        + "  3) 环境变量：export " + ENV_CLIENT_ID + "=...  export " + ENV_CLIENT_SECRET + "=..."));
        String baseUrl = credentials.baseUrl() != null ? credentials.baseUrl() : configuredBaseUrl();
        return withCredentials(credentials.clientId(), credentials.clientSecret(), baseUrl, kind);
    }

    /** 凭据三元组。 */
    public record Credentials(String clientId, String clientSecret, String baseUrl) {
    }

    /** 是否已配置凭据（本地文件或环境变量任一存在）。 */
    public static boolean isConfigured() {
        return loadCredentials().isPresent();
    }

    /**
     * 按优先级加载凭据：本地 {@value #CONFIG_FILE} → 环境变量。
     *
     * <p>本地文件用 {@code java.util.Properties} 解析，支持 {@code key=value}，
     * 键名同时接受 {@code client.id} 与 {@code OZON_SANDBOX_CLIENT_ID} 两种写法。</p>
     */
    public static Optional<Credentials> loadCredentials() {
        Optional<Credentials> fromFile = loadFromFile();
        if (fromFile.isPresent()) {
            return fromFile;
        }
        Optional<String> id = env(ENV_CLIENT_ID);
        Optional<String> secret = env(ENV_CLIENT_SECRET);
        if (id.isPresent() && secret.isPresent()) {
            return Optional.of(new Credentials(id.get(), secret.get(), env(ENV_BASE_URL).orElse(null)));
        }
        return Optional.empty();
    }

    private static Optional<Credentials> loadFromFile() {
        for (Path candidate : configFileCandidates()) {
            if (!Files.isRegularFile(candidate)) {
                continue;
            }
            try (var in = Files.newInputStream(candidate)) {
                var props = new java.util.Properties();
                props.load(in);
                String id = firstNonBlank(props.getProperty("client.id"), props.getProperty("clientId"),
                        props.getProperty(ENV_CLIENT_ID));
                String secret = firstNonBlank(props.getProperty("client.secret"), props.getProperty("clientSecret"),
                        props.getProperty(ENV_CLIENT_SECRET));
                if (id != null && secret != null) {
                    String baseUrl = firstNonBlank(props.getProperty("base.url"), props.getProperty("baseUrl"));
                    return Optional.of(new Credentials(id, secret, baseUrl));
                }
            } catch (IOException e) {
                throw new IllegalStateException("读取 " + candidate + " 失败：" + e.getMessage(), e);
            }
        }
        return Optional.empty();
    }

    /** 模块目录名，配置文件放在这里。 */
    public static final String MODULE_DIR = "ozon4j-test";

    /**
     * 按优先级查找配置文件。
     *
     * <p>配置文件属于 {@code ozon4j-test} 模块，因此优先在模块目录里找；
     * 同时兼容在模块目录内直接执行测试（工作目录就是模块目录）的情形。</p>
     */
    private static java.util.List<Path> configFileCandidates() {
        java.util.List<Path> list = new java.util.ArrayList<>();
        // 1) 当前就在模块目录里
        list.add(Path.of(CONFIG_FILE));
        // 2) 从仓库根目录执行：ozon4j-test/sandbox.properties
        list.add(Path.of(MODULE_DIR, CONFIG_FILE));
        // 3) 从模块子目录执行（最多退两级）
        list.add(Path.of("..", CONFIG_FILE));
        list.add(Path.of("..", MODULE_DIR, CONFIG_FILE));
        list.add(Path.of("..", "..", MODULE_DIR, CONFIG_FILE));
        return list;
    }

    private static String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v.strip();
            }
        }
        return null;
    }

    /** 读取沙箱地址（可用环境变量或配置文件覆盖）。 */
    public static String configuredBaseUrl() {
        return loadCredentials().map(Credentials::baseUrl)
                .filter(u -> u != null && !u.isBlank())
                .orElseGet(() -> env(ENV_BASE_URL).orElse(DEFAULT_BASE_URL));
    }

    // ------------------------------------------------------------------ OAuth

    /**
     * 通过 {@code POST /oauth/token} 获取访问令牌（OAuth2 client_credentials）。
     */
    static String fetchAccessToken(String baseUrl, String clientId, String clientSecret) throws IOException {
        String body = "grant_type=client_credentials"
                + "&client_id=" + URLEncoder.encode(clientId, StandardCharsets.UTF_8)
                + "&client_secret=" + URLEncoder.encode(clientSecret, StandardCharsets.UTF_8);

        HttpClient http = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(trimSlash(baseUrl) + "/oauth/token"))
                .timeout(Duration.ofSeconds(40))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response;
        try {
            response = http.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("获取沙箱令牌被中断", e);
        }

        int status = response.statusCode();
        String text = response.body() == null ? "" : response.body();
        if (status == 307 || text.contains("__rr")) {
            throw new IllegalStateException(
                    "沙箱拒绝了请求（HTTP " + status + "，Ozon 人机校验 __rr 挑战）。"
                            + "这不是凭据问题：沙箱前置了反爬，非浏览器客户端可能被拦。"
                            + "请换网络环境重试，或改用 OzonTestServer 做单元测试。");
        }
        if (status < 200 || status >= 300) {
            throw new IllegalStateException("获取沙箱令牌失败：HTTP " + status + "，响应：" + brief(text));
        }

        JsonNode root;
        try {
            root = new ObjectMapper().readTree(text);
        } catch (Exception e) {
            throw new IllegalStateException("沙箱令牌响应不是 JSON：" + brief(text), e);
        }
        String token = root.path("access_token").asText("");
        if (token.isBlank()) {
            throw new IllegalStateException("沙箱令牌响应缺少 access_token：" + brief(text));
        }
        return token;
    }

    private static String brief(String text) {
        String one = text.replaceAll("\\s+", " ").strip();
        return one.length() > 200 ? one.substring(0, 200) + "..." : one;
    }

    private static String trimSlash(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    private static Optional<String> env(String name) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? Optional.empty() : Optional.of(value.strip());
    }

    @Override
    public void close() {
        client.close();
    }
}
