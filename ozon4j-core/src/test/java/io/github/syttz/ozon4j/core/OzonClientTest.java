package io.github.syttz.ozon4j.core;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.result.OzonError;
import io.github.syttz.ozon4j.core.result.OzonErrorCode;
import io.github.syttz.ozon4j.model.sellerinfo.V1SellerInfoResponse;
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

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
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
            try (io.github.syttz.ozon4j.core.http.OzonHttpClient executor =
                         io.github.syttz.ozon4j.core.http.OzonHttpClients.create(
                                 OzonClientConfig.builder()
                                         .baseUrl("http://localhost:1")
                                         .clientId("c").apiKey("k")
                                         .httpClientKind(kind).build())) {
                assertEquals(kind, executor.kind(), "实现类型应为 " + kind);
            }
        }
        // JDK_HTTP + JODD_HTTP + OK_HTTP + HTTP_COMPONENTS
        // （不提供 APACHE_HTTP：HC4 已老旧，新项目无存量包袱，与 WxJava 的差异见 HttpClientKind 注释）
        assertEquals(4, HttpClientKind.values().length);
    }

    @Test
    void exceptionExposesErrorDetails() {
        OzonError error = OzonError.builder().httpStatus(400).code(3).message("m").build();
        OzonErrorException e = new OzonErrorException(error);
        assertEquals(400, e.getHttpStatus());
        assertEquals(3, e.getCode());
        assertEquals(error, e.getError());
    }

    // ------------------------------------------------------------------ 二进制响应

    /**
     * Ozon 有 10 个接口直接返回 PDF/PNG 二进制流。
     * 必须原样拿到字节，不能被字符串化（否则非 UTF-8 数据会损坏）。
     */
    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void binaryResponseReturnsRawBytes(HttpClientKind kind) throws Exception {
        // 含非 UTF-8 字节和 NUL 的"PDF"，字符串化必定损坏
        byte[] pdf = new byte[] {'%', 'P', 'D', 'F', '-', '1', '.', '4', 0x00, (byte) 0xFF, (byte) 0xD8, 0x00, 0x7F};
        server.enqueue(new MockResponse().setResponseCode(200)
                .setHeader("Content-Type", "application/pdf")
                .setBody(new okio.Buffer().write(pdf)));

        try (var executor = io.github.syttz.ozon4j.core.http.OzonHttpClients.create(
                OzonClientConfig.builder()
                        .baseUrl(server.url("/").toString())
                        .clientId("c").apiKey("k")
                        .httpClientKind(kind).build())) {
            byte[] actual = executor.post("/v2/posting/fbs/act/get-pdf", null, byte[].class);
            assertArrayEquals(pdf, actual, "二进制字节必须原样返回，不能损坏");
        }
    }

    @Test
    void binaryContentTypeIsPreservedAsBytes() throws Exception {
        // PNG 魔数 + 非 UTF-8 数据
        byte[] png = new byte[] {(byte) 0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0x00, (byte) 0xC3, (byte) 0x28};
        server.enqueue(new MockResponse().setResponseCode(200)
                .setHeader("Content-Type", "image/png")
                .setBody(new okio.Buffer().write(png)));

        byte[] actual = client(HttpClientKind.JDK_HTTP, 0)
                .post("/v2/posting/fbs/act/get-barcode", null, byte[].class);
        assertArrayEquals(png, actual);
    }

    // ------------------------------------------------------------------ multipart 请求

    /** multipart 请求要把文件字节原样发出，并带上正确的 boundary。 */
    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void multipartRequestIsSentCorrectly(HttpClientKind kind) throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200).setBody("{}"));

        byte[] pdf = new byte[] {'%', 'P', 'D', 'F', 0x00, (byte) 0xFF, 0x7F};
        var form = io.github.syttz.ozon4j.core.http.MultipartBody.builder()
                .text("name", "产品合格证")
                .text("number", "CERT-001")
                .file("files", "cert.pdf", pdf, "application/pdf")
                .build();

        try (var executor = io.github.syttz.ozon4j.core.http.OzonHttpClients.create(
                OzonClientConfig.builder()
                        .baseUrl(server.url("/").toString())
                        .clientId("c").apiKey("k")
                        .httpClientKind(kind).build())) {
            executor.post("/v1/product/certificate/create", form);
        }

        RecordedRequest sent = server.takeRequest();
        String contentType = sent.getHeader("Content-Type");
        assertNotNull(contentType, "必须设置 Content-Type");
        assertTrue(contentType.startsWith("multipart/form-data; boundary="), contentType);
        String boundary = contentType.substring(contentType.indexOf("boundary=") + 9);
        assertEquals(form.boundary(), boundary, "boundary 应与 MultipartBody 一致");

        byte[] body = readAllBytes(sent);
        String text = new String(body, java.nio.charset.StandardCharsets.ISO_8859_1);
        assertTrue(text.contains("Content-Disposition: form-data; name=\"name\""), "应有文本分片 name");
        assertTrue(text.contains("Content-Disposition: form-data; name=\"files\"; filename=\"cert.pdf\""),
                "应有文件分片并带 filename");
        assertTrue(text.contains("Content-Type: application/pdf"), "文件分片应有 Content-Type");
        assertTrue(text.endsWith("--" + boundary + "--\r\n"), "应以结束 boundary 收尾");

        // 文件字节必须原样出现（含 NUL 和非 UTF-8 字节）
        assertTrue(indexOf(body, pdf) >= 0, "PDF 原始字节必须完整发送");
    }

    @Test
    void multipartBodySerializesCorrectly() throws Exception {
        byte[] content = new byte[] {1, 2, 0x00, (byte) 0xFF};
        var form = io.github.syttz.ozon4j.core.http.MultipartBody.builder()
                .text("k", "v")
                .file("f", "a.png", content)
                .build();
        assertEquals("image/png", form.parts().get(1).contentType(), "按扩展名推断类型");

        byte[] bytes = form.toByteArray();
        assertTrue(indexOf(bytes, content) >= 0, "原始字节应出现在序列化结果中");
        assertTrue(new String(bytes, java.nio.charset.StandardCharsets.ISO_8859_1)
                .contains("boundary".replace("boundary", "name=\"k\"")));
    }

    private static byte[] readAllBytes(RecordedRequest request) throws Exception {
        var in = request.getBody();
        return in.readByteArray();
    }

    private static int indexOf(byte[] haystack, byte[] needle) {
        outer:
        for (int i = 0; i <= haystack.length - needle.length; i++) {
            for (int j = 0; j < needle.length; j++) {
                if (haystack[i + j] != needle[j]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }

    // ------------------------------------------------------------------ 环境切换

    @Test
    void environmentSetsBaseUrl() {
        OzonClientConfig config = OzonClientConfig.builder()
                .environment(OzonEnvironment.LOTMI)
                .clientId("c").apiKey("k")
                .build();
        assertEquals("https://api-seller.lotmi.cn", config.getBaseUrl());
        assertEquals(OzonEnvironment.LOTMI, config.getEnvironment());
    }

    @Test
    void baseUrlOverridesEnvironment() {
        OzonClientConfig config = OzonClientConfig.builder()
                .environment(OzonEnvironment.LOTMI)
                .baseUrl("https://custom.example.com")
                .clientId("c").apiKey("k")
                .build();
        assertEquals("https://custom.example.com", config.getBaseUrl());
    }

    @Test
    void environmentIsDetectedFromBaseUrl() {
        assertEquals(OzonEnvironment.PRODUCTION,
                OzonEnvironment.fromUrl("https://api-seller.ozon.ru"));
        assertEquals(OzonEnvironment.LOTMI,
                OzonEnvironment.fromUrl("https://api-seller.lotmi.cn/"));
        assertEquals(OzonEnvironment.SANDBOX,
                OzonEnvironment.fromUrl("https://api-seller-sandbox.ozon.ru"));
        // 自定义地址归为 PRODUCTION（无法识别时）
        assertEquals(OzonEnvironment.PRODUCTION,
                OzonEnvironment.fromUrl("https://custom.example.com"));
    }

    @Test
    void lotmiClientSendsSameAuthHeaders() throws Exception {
        server.enqueue(new MockResponse().setResponseCode(200)
                .setBody("{\"company\":{\"name\":\"ACME\"}}"));

        try (OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
                .environment(OzonEnvironment.LOTMI)
                .baseUrl(server.url("/").toString())      // 指向 mock，验证请求头
                .clientId("123").apiKey("key")
                .build())) {
            client.sellerInfoApi().sellerInfo();
        }

        RecordedRequest req = server.takeRequest();
        // LOTMI 与 Ozon 用同样的认证头
        assertEquals("123", req.getHeader("Client-Id"));
        assertEquals("key", req.getHeader("Api-Key"));
    }
}
