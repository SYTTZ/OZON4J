package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;

import java.io.IOException;
import io.github.syttz.ozon4j.core.result.OzonErrorCode;
import io.github.syttz.ozon4j.model.sellerinfo.V1SellerInfoResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * OzonTestServer 自身的行为测试。
 */
class OzonTestServerTest {

    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void servesSuccessAndRecordsRequest(HttpClientKind kind) throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());

            OzonClient client = server.client(kind);
            V1SellerInfoResponse resp = client.sellerInfoApi().sellerInfo();
            assertEquals("ACME", resp.getCompany().getName());

            OzonTestServer.RecordedRequest req = server.lastRequest();
            assertNotNull(req);
            assertEquals("POST", req.method());
            assertEquals("/v1/seller/info", req.path());
            assertEquals("c", req.header("Client-Id"));
            assertEquals("k", req.header("Api-Key"));
        }
    }

    @Test
    void servesOzonErrorBodies() throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            server.on("/v1/a", 400, OzonResponses.invalidArgument("offer_id 无效"));
            server.on("/v1/b", 429, OzonResponses.rateLimited());

            OzonClient client = server.client();

            OzonErrorException e1 = assertThrows(OzonErrorException.class, () -> client.post("/v1/a", null));
            assertEquals(OzonErrorCode.INVALID_ARGUMENT, e1.getError().getErrorCode());
            assertTrue(e1.getError().getMessage().contains("offer_id"));

            OzonErrorException e2 = assertThrows(OzonErrorException.class, () -> client.post("/v1/b", null));
            assertEquals(429, e2.getHttpStatus());
            assertEquals("RESOURCE_EXHAUSTED", e2.getError().getCodeName());
        }
    }

    @Test
    void sequencesResponsesForRetryTests() throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            server.on("/v1/x", OzonStub.json(429, OzonResponses.rateLimitedNumeric()), OzonStub.ok("{\"ok\":true}"));

            OzonClient client = server.client("c", "k");
            // 第一次 429 失败
            OzonErrorException e = assertThrows(OzonErrorException.class, () -> client.postRaw("/v1/x", null));
            assertEquals(429, e.getHttpStatus());
            // 第二次成功
            assertEquals("{\"ok\":true}", client.postRaw("/v1/x", null));

            assertEquals(2, server.requestCount("/v1/x"));
        }
    }

    @Test
    void unknownPathReturns404WithOzonError() throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            OzonClient client = server.client();
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.post("/v1/not-stubbed", null));
            assertEquals(404, e.getHttpStatus());
            assertEquals(OzonErrorCode.NOT_FOUND, e.getError().getErrorCode());
        }
    }

    @Test
    void resetClearsStubsAndRequests() throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            server.on("/v1/a", 200, "{}");
            server.client().post("/v1/a", null);
            assertEquals(1, server.getRequests().size());

            server.reset();
            assertTrue(server.getRequests().isEmpty());
            assertThrows(OzonErrorException.class, () -> server.client().post("/v1/a", null));
        }
    }

    @Test
    void startsOnFixedPort() throws Exception {
        int port = findFreePort();
        try (OzonTestServer server = OzonTestServer.start(port)) {
            assertEquals(port, server.port());
            assertEquals("http://127.0.0.1:" + port, server.baseUrl());

            server.on("/v1/seller/info", 200, OzonResponses.sellerInfo());
            // 用固定地址访问，模拟"被测代码里写死了 baseUrl"的场景
            OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
                    .baseUrl("http://127.0.0.1:" + port)
                    .clientId("c").apiKey("k")
                    .build());
            assertEquals("ACME", client.sellerInfoApi().sellerInfo().getCompany().getName());
        }
    }

    @Test
    void fixedPortConflictGivesClearError() throws Exception {
        int port = findFreePort();
        try (OzonTestServer first = OzonTestServer.start(port)) {
            assertFalse(OzonTestServer.isPortAvailable(port));

            IOException e = assertThrows(IOException.class, () -> OzonTestServer.start(port));
            assertTrue(e.getMessage().contains(String.valueOf(port)), e.getMessage());
            assertTrue(e.getMessage().contains("已被占用"), e.getMessage());
        }
        // 关闭后端口应可复用
        assertTrue(OzonTestServer.isPortAvailable(port));
    }

    @Test
    void invalidPortIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> OzonTestServer.start(-1));
        assertThrows(IllegalArgumentException.class, () -> OzonTestServer.start(70000));
    }

    private static int findFreePort() throws IOException {
        try (java.net.ServerSocket socket = new java.net.ServerSocket(0, 1, java.net.InetAddress.getByName("127.0.0.1"))) {
            return socket.getLocalPort();
        }
    }

    @Test
    void baseUrlAndPort() throws Exception {
        try (OzonTestServer server = OzonTestServer.start()) {
            assertTrue(server.baseUrl().startsWith("http://127.0.0.1:"));
            assertTrue(server.port() > 0);
        }
    }
}
