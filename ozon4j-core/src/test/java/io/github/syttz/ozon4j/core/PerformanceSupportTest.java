package io.github.syttz.ozon4j.core;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.core.http.UrlBuilder;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Performance API 相关机制：URL 编码、query 拼接、动态令牌注入。
 */
class PerformanceSupportTest {

    private MockWebServer server;

    @BeforeEach
    void setUp() throws Exception {
        server = new MockWebServer();
        server.start();
    }

    @AfterEach
    void tearDown() throws Exception {
        server.shutdown();
    }

    @Test
    @DisplayName("URL 编码：路径段里的斜杠和空格都会被编码")
    void urlEncoding() {
        assertEquals("123", UrlBuilder.encode("123"));
        assertEquals("a%2Fb", UrlBuilder.encode("a/b"));
        assertEquals("hello%20world", UrlBuilder.encode("hello world"));
        assertEquals("", UrlBuilder.encode(null));
    }

    @Test
    @DisplayName("query：基本 key=value 拼接")
    void basicQuery() {
        assertEquals(
                "/api/client/campaign?page=1&pageSize=20",
                UrlBuilder.query("/api/client/campaign", "page", 1, "pageSize", 20));
    }

    @Test
    @DisplayName("query：集合展开为同名多值，null 被跳过")
    void collectionAndNull() {
        String url = UrlBuilder.query("/api/client/campaign",
                "campaignIds", List.of("111", "222"),
                "state", null,
                "page", 1);
        assertEquals("/api/client/campaign?campaignIds=111&campaignIds=222&page=1", url);
    }

    @Test
    @DisplayName("query：非法参数个数会被拒绝")
    void oddArguments() {
        assertThrows(IllegalArgumentException.class, () -> UrlBuilder.query("/x", "onlyName"));
    }

    @Test
    @DisplayName("tokenSupplier：每次请求都会向供应者取当前令牌")
    void tokenSupplierInjectsBearer() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        AtomicReference<String> current = new AtomicReference<>("token-v1");
        OzonClientConfig config = OzonClientConfig.builder()
                .baseUrl(server.url("/").toString())
                .tokenSupplier(current::get)
                .build();

        try (OzonHttpClient http = OzonHttpClients.create(config)) {
            http.post("/api/client/campaign", null, Object.class);
            RecordedRequest first = server.takeRequest();
            assertEquals("Bearer token-v1", first.getHeader("Authorization"),
                    "第一次请求应使用 v1 令牌");

            current.set("token-v2");
            http.post("/api/client/campaign", null, Object.class);
            RecordedRequest second = server.takeRequest();
            assertEquals("Bearer token-v2", second.getHeader("Authorization"),
                    "令牌刷新后下一次请求应使用 v2");
        }
    }

    @Test
    @DisplayName("带 query 的路径会原样进入请求 URL")
    void queryPathReachesServer() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        String path = UrlBuilder.query("/api/client/campaign/" + UrlBuilder.encode("777") + "/objects",
                "page", 1, "pageSize", 20);

        OzonClientConfig config = OzonClientConfig.builder()
                .baseUrl(server.url("/").toString())
                .tokenSupplier(() -> "t")
                .build();

        try (OzonHttpClient http = OzonHttpClients.create(config)) {
            http.post(path, null, Object.class);
            RecordedRequest request = server.takeRequest();
            assertTrue(request.getPath().contains("/api/client/campaign/777/objects"),
                    "路径应包含 campaignId: " + request.getPath());
            assertTrue(request.getPath().contains("page=1"), "应包含 query 参数: " + request.getPath());
        }
    }

    @Test
    @DisplayName("tokenSupplier 为 null 时回退到静态 accessToken")
    void fallsBackToStaticToken() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        OzonClientConfig config = OzonClientConfig.builder()
                .baseUrl(server.url("/").toString())
                .accessToken("static-token")
                .build();

        try (OzonHttpClient http = OzonHttpClients.create(config)) {
            http.post("/x", null, Object.class);
            RecordedRequest request = server.takeRequest();
            assertEquals("Bearer static-token", request.getHeader("Authorization"));
        }
    }

    @Test
    @DisplayName("tokenSupplier 存在时不会发送 Client-Id / Api-Key")
    void noClientHeadersWithSupplier() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        OzonClientConfig config = OzonClientConfig.builder()
                .baseUrl(server.url("/").toString())
                .tokenSupplier(() -> "tok")
                .build();

        try (OzonHttpClient http = OzonHttpClients.create(config)) {
            http.post("/x", null, Object.class);
            RecordedRequest request = server.takeRequest();
            assertEquals(null, request.getHeader("Client-Id"));
            assertEquals(null, request.getHeader("Api-Key"));
            assertEquals("Bearer tok", request.getHeader("Authorization"));
        }
    }
}
