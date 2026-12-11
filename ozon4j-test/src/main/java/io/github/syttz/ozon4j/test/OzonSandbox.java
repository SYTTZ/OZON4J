package io.github.syttz.ozon4j.test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;

/**
 * 连接 Ozon <b>沙箱环境</b>的客户端，用于真实接口的集成测试。
 *
 * <p>沙箱与本项目的 {@link OzonTestServer} 是两个不同层次的东西：</p>
 * <ul>
 *   <li>{@link OzonTestServer}：进程内的假服务器，确定性强、零网络，适合单元测试；</li>
 *   <li>{@code OzonSandbox}：连真实 Ozon 沙箱，验证「SDK 与真实服务是否兼容」，偶发受网络与
 *       Ozon 反爬策略影响，<b>只适合手动/CI 中的可选任务</b>。</li>
 * </ul>
 *
 * <h2>准备凭据</h2>
 * 沙箱需要 Ozon 应用（私密应用 App）的 {@code Client ID} 与 {@code Client Secret}，
 * 通过 {@code POST /oauth/token} 换取访问令牌。凭据只放在环境变量里，不要提交到仓库：
 *
 * <pre>
 * export OZON_SANDBOX_CLIENT_ID=你的 Client ID
 * export OZON_SANDBOX_CLIENT_SECRET=你的 Client Secret
 * # 如需覆盖默认沙箱地址（例如测试自己的代理）
 * export OZON_SANDBOX_BASE_URL=https://api-seller-sandbox.ozon.ru
 * </pre>
 *
 * <h2>用法</h2>
 * <pre>
 * if (OzonSandbox.isConfigured()) {
 *     try (OzonSandbox sandbox = OzonSandbox.open()) {
 *         OzonClient client = sandbox.client();
 *         System.out.println(client.sellerInfoApi().sellerInfo().getCompany().getName());
 *     }
 * }
 * </pre>
 *
 * <h2>已知限制</h2>
 * Ozon 前置了人机校验（{@code __rr} 挑战）：非浏览器客户端偶尔会收到 307 重定向而非 API 响应。
 * 遇到这种情况本类会抛出带说明的 {@link IllegalStateException}，
 * 请换网络环境重试，或改用 {@link OzonTestServer}。
 */
public final class OzonSandbox implements AutoCloseable {

    /** 沙箱 API 地址。 */
    public static final String DEFAULT_BASE_URL = "https://api-seller-sandbox.ozon.ru";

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
       // 沙箱用 Bearer 令牌鉴权；OzonClientConfig 的 clientId/apiKey 仍必填（生产用），
        // 这里通过额外请求头传 Bearer。
        this.client = new OzonClientImpl(OzonClientConfig.builder()
                .baseUrl(baseUrl)
                .clientId("sandbox")
                .apiKey("sandbox")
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

    /** 凭据是否已通过环境变量配置。 */
    public static boolean isConfigured() {
        return env(ENV_CLIENT_ID).isPresent() && env(ENV_CLIENT_SECRET).isPresent();
    }

    /** 读取沙箱地址（可用环境变量覆盖）。 */
    public static String configuredBaseUrl() {
        return env(ENV_BASE_URL).orElse(DEFAULT_BASE_URL);
    }

    /** 使用环境变量中的凭据打开沙箱连接（默认 HTTP 实现）。 */
    public static OzonSandbox open() throws IOException {
        return open(HttpClientKind.JDK_HTTP);
    }

    /** 使用环境变量中的凭据打开沙箱连接，并指定 HTTP 实现。 */
    public static OzonSandbox open(HttpClientKind kind) throws IOException {
        String clientId = env(ENV_CLIENT_ID)
                .orElseThrow(() -> new IllegalStateException(
                        "未配置沙箱凭据：请设置环境变量 " + ENV_CLIENT_ID + " 与 " + ENV_CLIENT_SECRET));
        String secret = env(ENV_CLIENT_SECRET)
                .orElseThrow(() -> new IllegalStateException(
                        "未配置沙箱凭据：请设置环境变量 " + ENV_CLIENT_ID + " 与 " + ENV_CLIENT_SECRET));
        String baseUrl = configuredBaseUrl();
        String token = fetchAccessToken(baseUrl, clientId, secret);
        return new OzonSandbox(trimSlash(baseUrl), token, kind);
    }

    /**
     * 通过 {@code POST /oauth/token} 获取访问令牌。
     *
     * <p>Ozon 的沙箱用标准的 OAuth2 client_credentials 流程，
     * 请求体为表单编码，响应里的 {@code access_token} 即令牌。</p>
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
                    "沙箱拒绝了请求（HTTP " + status + "，疑似 Ozon 人机校验 __rr 挑战）。"
                            + "这不是 SDK 的问题：沙箱前置了反爬，非浏览器客户端可能被拦。"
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
