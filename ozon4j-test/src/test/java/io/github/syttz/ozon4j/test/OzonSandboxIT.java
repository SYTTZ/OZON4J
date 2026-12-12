package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 连接 <b>真实 Ozon 沙箱</b>的集成测试。
 *
 * <p><b>未配置凭据时整类自动跳过</b>，不影响常规构建。</p>
 *
 * <h2>⚠️ 凭据安全</h2>
 * <p><b>不要把 Client ID / Secret 写在这个文件里</b>——这个类会提交到仓库。
 * 凭据只放 {@code sandbox.properties}（已 .gitignore）或 CI secrets。</p>
 *
 * <h2>怎么配凭据</h2>
 *
 * <p><b>方式一：项目根目录放 {@code sandbox.properties}</b>（推荐）</p>
 * <pre>
 * client.id=你的 Client ID
 * client.secret=你的 Client Secret
 * </pre>
 * <p>文件已在 .gitignore 中，不会进版本库。放好后直接跑：</p>
 * <pre>mvn test -Dtest=OzonSandboxIT</pre>
 *
 * <p><b>方式二：环境变量</b>（CI 用）</p>
 * <pre>
 * export OZON_SANDBOX_CLIENT_ID=...
 * export OZON_SANDBOX_CLIENT_SECRET=...
 * </pre>
 *
 * <p><b>方式三：从配置中心读取后传参</b>（不要在调用处写死）</p>
 * <pre>
 * try (OzonSandbox sb = OzonSandbox.withCredentials("你的 Client ID", "你的 Client Secret")) {
 *     System.out.println(sb.client().sellerInfoApi().sellerInfo().getCompany().getName());
 * }
 * </pre>
 */
@EnabledIf("sandboxConfigured")
class OzonSandboxIT {

    /** JUnit 条件：只有配置了凭据才运行本类。 */
    static boolean sandboxConfigured() {
        return OzonSandbox.loadCredentials().isPresent();
    }

    @Test
    void credentialsAreLoaded() {
        var credentials = OzonSandbox.loadCredentials();
        assertTrue(credentials.isPresent(), "应能读到凭据");
        assertNotNull(credentials.get().clientId());
        assertNotNull(credentials.get().clientSecret());
    }

    /** 能拿到 OAuth 令牌，说明表单流程与凭据都正确。 */
    @Test
    void canFetchOAuthToken() throws Exception {
        var credentials = OzonSandbox.loadCredentials().orElseThrow();
        String token = OzonSandbox.fetchAccessToken(
                OzonSandbox.configuredBaseUrl(), credentials.clientId(), credentials.clientSecret());
        assertNotNull(token, "应拿到 access_token");
        assertTrue(token.length() > 10, "令牌长度异常：" + token.length());
    }

    /** sellerInfo 最轻，用它确认端到端（鉴权 + 序列化 + 反序列化）。 */
    @Test
    void sellerInfoReturnsTypedModel() throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open()) {
            var info = sandbox.client().sellerInfoApi().sellerInfo();
            assertNotNull(info, "应返回强类型响应");
            assertNotNull(info.getCompany(), "应解析出 company 字段");
            System.out.println("沙箱返回卖家名称：" + info.getCompany().getName());
        }
    }

    /** 错误令牌应得到结构化错误，而不是网络异常。 */
    @Test
    void invalidTokenProducesStructuredError() {
        OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
                .baseUrl(OzonSandbox.configuredBaseUrl())
                .accessToken("invalid-token-for-test")
                .maxRetries(0)
                .build());
        try {
            OzonErrorException e = assertThrows(OzonErrorException.class,
                    () -> client.sellerInfoApi().sellerInfo());
            assertTrue(e.getHttpStatus() == 401 || e.getHttpStatus() == 403 || e.getHttpStatus() == 307,
                    "意外的状态码：" + e.getHttpStatus());
        } finally {
            client.close();
        }
    }

    /** 四种 HTTP 实现都应能与沙箱通信。 */
    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void everyHttpClientWorksAgainstSandbox(HttpClientKind kind) throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open(kind)) {
            assertNotNull(sandbox.client().sellerInfoApi().sellerInfo(), kind + " 应能拿到沙箱响应");
        }
    }
}
