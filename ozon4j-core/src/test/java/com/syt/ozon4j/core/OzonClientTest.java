package com.syt.ozon4j.core;

import com.syt.ozon4j.core.api.OzonClient;
import com.syt.ozon4j.core.api.impl.OzonClientImpl;
import com.syt.ozon4j.core.config.OzonClientConfig;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.HttpClientKind;
import com.syt.ozon4j.core.result.OzonError;
import com.syt.ozon4j.core.result.OzonErrorCode;
import com.syt.ozon4j.model.sellerinfo.V1SellerInfoResponse;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.Duration;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 用 MockWebServer 验证 client 的核心行为（与 WxJava 一致：同步调用 + 受检异常）。
 * 网络相关用例对 JDK_HTTP 与 OK_HTTP 两套实现各跑一遍。
 */
class OzonClientTest {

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

    private OzonClient client(HttpClientKind kind, int maxRetries) {
        return new OzonClientImpl(OzonClientConfig.builder()
                .baseUrl(server.url("/").toString())
                .clientId("test-client")
                .apiKey("test-key")
                .httpClientKind(kind)
                .maxRetries(maxRetries)
                .retryBaseMillis(10)
                .callTimeout(Duration.ofSeconds(5))
                .build());
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void successParsesBodyAndSendsAuthHeaders(HttpClientKind kind) throws Exception {
        server.enqueue(new MockResponse()
                .setResponseCode(200)
                .setHeader("Content-Type", "application/json")
                .setBody("{\"company\":{\"name\":\"ACME\"},\"rating\":[{\"name\":\"r\"}]}"));

        try (OzonClient client = client(kind, 0)) {
            V1SellerInfoResponse value = client.sellerInfoApi().sellerInfo();
            assertNotNull(value);
            assertNotNull(value.getCompany());
            assertEquals("ACME", value.getCompany().getName());

            RecordedRequest request = server.takeRequest();
            assertEquals("/v1/seller/info", request.getPath());
            assertEquals("POST", request.getMethod());
            assertEquals("test-client", request.getHeader("Client-Id"));
            assertEquals("test-key", request.getHeader("Api-Key"));
            // 没有请求体时发送 {}
            assertEquals("{}", request.getBody().readUtf8());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void numericErrorCodeBecomesException(HttpClientKind kind) {
        server.enqueue(new MockResponse()
                .setResponseCode(400)
                .setBody("{\"code\":3,\"message\":\"invalid offer_id\",\"details\":[]}"));

        try (OzonClient client = client(kind, 0)) {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            OzonError error = e.getError();
            assertEquals(400, e.getHttpStatus());
            assertEquals(3, e.getCode());
            assertEquals("invalid offer_id", error.getMessage());
            assertTrue(!e.isTransportError());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void stringErrorCodeIsKeptAsCodeName(HttpClientKind kind) {
        // 429 的官方示例里 code 是字符串 "RESOURCE_EXHAUSTED"
        server.enqueue(new MockResponse()
                .setResponseCode(429)
                .setBody("{\"code\":\"RESOURCE_EXHAUSTED\",\"message\":\"Retry after 120 seconds\"}"));

        try (OzonClient client = client(kind, 0)) {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            assertEquals(429, e.getHttpStatus());
            assertEquals("RESOURCE_EXHAUSTED", e.getError().getCodeName());
            assertTrue(e.getError().getMessage().contains("Retry"));
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void messageOnlyErrorBodyStillProducesMessage(HttpClientKind kind) {
        server.enqueue(new MockResponse()
                .setResponseCode(400)
                .setBody("{\"message\":\"report too large\"}"));

        try (OzonClient client = client(kind, 0)) {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            assertEquals("report too large", e.getError().getMessage());
            assertEquals(-1, e.getCode());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void retriesOn429ThenSucceeds(HttpClientKind kind) throws Exception {
        server.enqueue(new MockResponse().setResponseCode(429).setBody("{\"code\":8,\"message\":\"limit\"}"));
        server.enqueue(new MockResponse().setResponseCode(200)
                .setBody("{\"company\":{\"name\":\"ACME\"}}"));

        try (OzonClient client = client(kind, 2)) {
            V1SellerInfoResponse value = client.sellerInfoApi().sellerInfo();
            assertNotNull(value);
            assertEquals(2, server.getRequestCount());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void doesNotRetryOn4xxClientError(HttpClientKind kind) {
        server.enqueue(new MockResponse().setResponseCode(400).setBody("{\"code\":3,\"message\":\"bad\"}"));
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        try (OzonClient client = client(kind, 2)) {
            assertThrows(OzonErrorException.class, () -> client.sellerInfoApi().sellerInfo());
            assertEquals(1, server.getRequestCount(), "400 不应该重试");
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void networkErrorBecomesTransportException(HttpClientKind kind) throws Exception {
        server.shutdown();

        try (OzonClient client = client(kind, 0)) {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            assertTrue(e.isTransportError(), () -> "expected transport error: " + e.getError());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void invalidJsonOnSuccessStatusThrows(HttpClientKind kind) {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("not-json"));

        try (OzonClient client = client(kind, 0)) {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            assertTrue(e.getError().getMessage().contains("解析失败"), e.getError().getMessage());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void fallbackPostParsesArbitraryNewApi(HttpClientKind kind) throws Exception {
        // 模拟"Ozon 新增了接口但 SDK 还没生成方法"，用通用兜底调
        server.enqueue(new MockResponse().setResponseCode(200)
                .setBody("{\"result\":[{\"id\":1}]}"));

        try (OzonClient client = client(kind, 0)) {
            Map<?, ?> value = client.post("/v1/brand/new-endpoint", Map.of("q", "x"), Map.class);
            assertTrue(value.containsKey("result"));

            RecordedRequest request = server.takeRequest();
            assertEquals("/v1/brand/new-endpoint", request.getPath());
            assertEquals("{\"q\":\"x\"}", request.getBody().readUtf8());
        }
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void fallbackPostRawReturnsText(HttpClientKind kind) throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("<html>ok</html>"));

        try (OzonClient client = client(kind, 0)) {
            assertEquals("<html>ok</html>", client.postRaw("/v1/raw", "{}"));
        }
    }

    @Test
    void configRequiresCredentials() {
        assertThrows(IllegalStateException.class, () -> OzonClientConfig.builder().build());
        assertThrows(IllegalStateException.class,
                () -> OzonClientConfig.builder().clientId("x").build());
    }

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void responseHandlerReceivesParsedValue(HttpClientKind kind) throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200)
                .setBody("{\"company\":{\"name\":\"ACME\"}}"));

        // 对应 WxJava 的 RequestExecutor.execute(uri, data, handler, type)
        com.syt.ozon4j.core.http.OzonHttpClient executor = com.syt.ozon4j.core.http.OzonHttpClients
                .create(OzonClientConfig.builder()
                        .baseUrl(server.url("/").toString())
                        .clientId("c").apiKey("k")
                        .httpClientKind(kind).build());
        try {
            java.util.List<String> seen = new java.util.ArrayList<>();
            executor.execute("/v1/seller/info", null, V1SellerInfoResponse.class,
                    resp -> seen.add(resp.getCompany().getName()));
            assertEquals(java.util.List.of("ACME"), seen);
        } finally {
            executor.close();
        }
    }

    @Test
    void retrySettingsAreRuntimeMutable() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(429).setBody("{\"code\":8,\"message\":\"limit\"}"));
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{\"company\":{\"name\":\"ACME\"}}"));

        try (OzonClient client = client(HttpClientKind.JDK_HTTP, 0)) {
            // 构建时 0 次重试；运行中调大（对齐 WxJava 的 setMaxRetryTimes）
            client.setMaxRetryTimes(2);
            client.setRetrySleepMillis(5);
            assertNotNull(client.sellerInfoApi().sellerInfo());
            assertEquals(2, server.getRequestCount());
        }
    }

    @Test
    void errorCodeEnumResolvesNumericAndStringCodes() {
        assertEquals(OzonErrorCode.INVALID_ARGUMENT, OzonErrorCode.fromCode(3));
        assertEquals(OzonErrorCode.RESOURCE_EXHAUSTED, OzonErrorCode.fromCode(8));
        assertEquals(OzonErrorCode.RESOURCE_EXHAUSTED, OzonErrorCode.fromCodeName("RESOURCE_EXHAUSTED"));
        assertEquals(OzonErrorCode.RESOURCE_EXHAUSTED, OzonErrorCode.fromCodeName("resource-exhausted"));
        assertEquals(OzonErrorCode.UNSUPPORTED, OzonErrorCode.fromCode(9999));
        assertEquals(OzonErrorCode.UNSUPPORTED, OzonErrorCode.fromCodeName("NOT_A_CODE"));

        // 从错误对象解析
        OzonError numeric = OzonError.builder().code(3).message("m").build();
        assertEquals(OzonErrorCode.INVALID_ARGUMENT, numeric.getErrorCode());
        OzonError named = OzonError.builder().code(-1).codeName("RESOURCE_EXHAUSTED").message("m").build();
        assertEquals(OzonErrorCode.RESOURCE_EXHAUSTED, named.getErrorCode());
        assertTrue(OzonErrorCode.UNAVAILABLE.isRetryable());
        assertTrue(!OzonErrorCode.INVALID_ARGUMENT.isRetryable());
    }

    @Test
    void allHttpClientKindsCanBeCreated() throws Exception {
        // 五种实现的工厂都能正常创建（对应 WxJava 的 HttpClientType 四种 + JDK）
        for (HttpClientKind kind : HttpClientKind.values()) {
            try (com.syt.ozon4j.core.http.OzonHttpClient executor =
                         com.syt.ozon4j.core.http.OzonHttpClients.create(
                                 OzonClientConfig.builder()
                                         .baseUrl("http://localhost:1")
                                         .clientId("c").apiKey("k")
                                         .httpClientKind(kind).build())) {
                assertEquals(kind, executor.kind(), "实现类型应为 " + kind);
            }
        }
        // JDK_HTTP + JODD_HTTP + APACHE_HTTP + OK_HTTP + HTTP_COMPONENTS
        assertEquals(5, HttpClientKind.values().length);
    }

    @Test
    void exceptionExposesErrorDetails() {
        OzonError error = OzonError.builder().httpStatus(400).code(3).message("m").build();
        OzonErrorException e = new OzonErrorException(error);
        assertEquals(400, e.getHttpStatus());
        assertEquals(3, e.getCode());
        assertEquals(error, e.getError());
    }
}
