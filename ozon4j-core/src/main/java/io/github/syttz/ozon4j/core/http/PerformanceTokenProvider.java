package io.github.syttz.ozon4j.core.http;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;

/**
 * Ozon Performance API 的 OAuth2 令牌供应者。
 *
 * <p>用 {@code client_id} / {@code client_secret} 调
 * {@code POST /api/client/token} 换取 Bearer 令牌（约 30 分钟有效），
 * 缓存并在快过期前自动刷新。线程安全：双检锁保证并发下只发一次令牌请求。</p>
 */
public final class PerformanceTokenProvider {

    /** Ozon 全球站 Performance API 地址。 */
    public static final String OZON_BASE_URL = "https://api-performance.ozon.ru";
    /** LOTMI 中国跨境 Performance API 地址。 */
    public static final String LOTMI_BASE_URL = "https://api-performance.lotmi.cn";

    private final String baseUrl;
    private final String clientId;
    private final String clientSecret;
    private final Duration tokenCallTimeout;
    private final Duration tokenRefreshMargin;

    private volatile String cachedToken;
    private volatile Instant tokenExpiresAt = Instant.EPOCH;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(20))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();
    private final ObjectMapper mapper = new ObjectMapper();
    private final Object tokenLock = new Object();

    public PerformanceTokenProvider(String baseUrl, String clientId, String clientSecret,
                                    Duration tokenCallTimeout, Duration tokenRefreshMargin) {
        this.baseUrl = trimSlash(baseUrl);
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.tokenCallTimeout = tokenCallTimeout == null ? Duration.ofSeconds(30) : tokenCallTimeout;
        this.tokenRefreshMargin = tokenRefreshMargin == null ? Duration.ofSeconds(60) : tokenRefreshMargin;
    }

    /** 获取当前有效的 Bearer 令牌；过期（或快过期）时自动刷新。 */
    public String token() {
        String current = cachedToken;
        if (current != null && Instant.now().isBefore(tokenExpiresAt)) {
            return current;
        }
        synchronized (tokenLock) {
            if (cachedToken != null && Instant.now().isBefore(tokenExpiresAt)) {
                return cachedToken;
            }
            try {
                fetchToken();
            } catch (IOException e) {
                throw new IllegalStateException("获取 Performance 令牌失败：" + e.getMessage(), e);
            }
            return cachedToken;
        }
    }

    private void fetchToken() throws IOException {
        String requestBody = mapper.writeValueAsString(Map.of(
                "client_id", clientId,
                "client_secret", clientSecret,
                "grant_type", "client_credentials"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/client/token"))
                .timeout(tokenCallTimeout)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("获取令牌被中断", e);
        }

        int status = response.statusCode();
        String body = response.body() == null ? "" : response.body();
        if (status < 200 || status >= 300) {
            throw new IOException("获取 Performance 令牌失败：HTTP " + status + " " + brief(body));
        }

        JsonNode root = mapper.readTree(body);
        String token = root.path("access_token").asText("");
        if (token.isBlank()) {
            throw new IOException("响应缺少 access_token：" + brief(body));
        }
        long expiresIn = root.path("expires_in").asLong(1800);
        this.cachedToken = token;
        this.tokenExpiresAt = Instant.now().plusSeconds(expiresIn).minus(tokenRefreshMargin);
    }

    private static String brief(String s) {
        String one = s.replaceAll("\\s+", " ").strip();
        return one.length() > 200 ? one.substring(0, 200) + "..." : one;
    }

    private static String trimSlash(String s) {
        if (s == null || s.isBlank()) {
            return OZON_BASE_URL;
        }
        String r = s.strip();
        while (r.endsWith("/")) {
            r = r.substring(0, r.length() - 1);
        }
        return r;
    }
}
