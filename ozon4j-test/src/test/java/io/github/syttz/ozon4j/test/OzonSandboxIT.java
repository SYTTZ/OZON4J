package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * 连接 <b>真实 Ozon 沙箱</b>的集成测试。
 *
 * <p>默认<b>不会运行</b>：只有同时设置了下述环境变量才会执行，避免拖累常规构建
 * （沙箱依赖外网，且受 Ozon 人机校验影响）。</p>
 *
 * <pre>
 * export OZON_SANDBOX_CLIENT_ID=...
 * export OZON_SANDBOX_CLIENT_SECRET=...
 * mvn test -Dtest=OzonSandboxIT
 * </pre>
 *
 * <p>这些用例验证的是「SDK 与真实服务是否兼容」，
 * 与 {@link OzonTestServerTest}（模拟服务器、确定性强）互补。</p>
 */
@EnabledIfEnvironmentVariable(named = "OZON_SANDBOX_CLIENT_ID", matches = ".+")
class OzonSandboxIT {

    @Test
    void credentialsAreConfigured() {
        assumeTrue(OzonSandbox.isConfigured(), "未配置沙箱凭据");
        assertNotNull(OzonSandbox.configuredBaseUrl());
    }

    /** 最基本的冒烟：能拿到令牌说明 OAuth 流程通，且 SDK 的 Bearer 鉴权被接受。 */
    @Test
    void canFetchOAuthToken() throws Exception {
        var field = OzonSandbox.class.getDeclaredField("accessToken");
        field.setAccessible(true);

        try (OzonSandbox sandbox = OzonSandbox.open()) {
            String token = (String) field.get(sandbox);
            assertNotNull(token, "应拿到 access_token");
            assertTrue(token.length() > 10, "令牌长度异常：" + token.length());
        }
    }

    /** sellerInfo 是最轻的接口，用它确认端到端链路（鉴权 + 序列化 + 反序列化）。 */
    @Test
    void sellerInfoReturnsTypedModel() throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open()) {
            var info = sandbox.client().sellerInfoApi().sellerInfo();
            assertNotNull(info, "应返回强类型响应");
            assertNotNull(info.getCompany(), "应解析出 company 字段");
        }
    }

    /** 无认证时沙箱应返回结构化错误（而不是网络异常），验证错误解析链路。 */
    @Test
    void invalidTokenProducesStructuredError() {
        OzonClient client = new io.github.syttz.ozon4j.core.api.impl.OzonClientImpl(
                io.github.syttz.ozon4j.core.config.OzonClientConfig.builder()
                        .baseUrl(OzonSandbox.configuredBaseUrl())
                        .accessToken("invalid-token-for-test")
                        .maxRetries(0)
                        .build());
        try {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            // 401/403 都算合理；如果网络层被 __rr 拦，会是 307
            assertTrue(e.getHttpStatus() == 401 || e.getHttpStatus() == 403
                            || e.getHttpStatus() == 307,
                    "意外的状态码：" + e.getHttpStatus());
        } finally {
            client.close();
        }
    }

    /** 四种 HTTP 实现都应能与沙箱通信（验证各自的 Bearer 头与 TLS 行为）。 */
    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void everyHttpClientWorksAgainstSandbox(HttpClientKind kind) throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open(kind)) {
            var info = sandbox.client().sellerInfoApi().sellerInfo();
            assertNotNull(info, kind + " 应能拿到沙箱响应");
        }
    }
}
