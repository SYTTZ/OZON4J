package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    /**
     * 能拿到 OAuth 令牌，说明表单流程与凭据都正确。
     *
     * <p>默认禁用：沙箱前置 {@code __rr} 人机校验，本机稳定返回 307。
     * 换到能通过校验的网络后去掉 {@code @Disabled} 即可验证。</p>
     */
    @Disabled("沙箱前置 __rr 反爬，普通客户端稳定返回 307；LOTMI/生产不受影响")
    @Test
    void canFetchOAuthToken() throws Exception {
        var credentials = OzonSandbox.loadCredentials().orElseThrow();
        String token = OzonSandbox.fetchAccessToken(
                OzonSandbox.configuredBaseUrl(), credentials.clientId(), credentials.clientSecret());
        assertNotNull(token, "应拿到 access_token");
        assertTrue(token.length() > 10, "令牌长度异常：" + token.length());
    }

    /** sellerInfo 最轻，用它确认端到端（鉴权 + 序列化 + 反序列化）。默认禁用，原因同上。 */
    @Disabled("沙箱前置 __rr 反爬，普通客户端稳定返回 307；LOTMI/生产不受影响")
    @Test
    void sellerInfoReturnsTypedModel() throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open()) {
            var info = sandbox.client().sellerInfoApi().sellerInfo();
            assertNotNull(info, "应返回强类型响应");
            assertNotNull(info.getCompany(), "应解析出 company 字段");
            System.out.println("沙箱返回卖家名称：" + info.getCompany().getName());
        }
    }

    /** 错误令牌应得到结构化错误，而不是网络异常。默认禁用，原因同上。 */
    @Disabled("沙箱前置 __rr 反爬，普通客户端稳定返回 307；LOTMI/生产不受影响")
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

    /** 四种 HTTP 实现都应能与沙箱通信。默认禁用，原因同上。 */
    @Disabled("沙箱前置 __rr 反爬，普通客户端稳定返回 307；LOTMI/生产不受影响")
    @ParameterizedTest
    @EnumSource(HttpClientKind.class)
    void everyHttpClientWorksAgainstSandbox(HttpClientKind kind) throws Exception {
        try (OzonSandbox sandbox = OzonSandbox.open(kind)) {
            assertNotNull(sandbox.client().sellerInfoApi().sellerInfo(), kind + " 应能拿到沙箱响应");
        }
    }

    // ------------------------------------------------------------------ LOTMI

    /**
     * 生产与 LOTMI 用同一组凭据都能调通，且返回同一卖家。
     *
     * <p>这条用例验证「凭据通用」这一结论，也是 SDK 真实可用的最终证明。</p>
     */
    @Test
    void lotmiAndProductionShareCredentials() throws Exception {
        var credentials = OzonSandbox.loadCredentials().orElseThrow();

        String fromLotmi;
        String fromProd;
        try (OzonClient lotmi = client(OzonEnvironment.LOTMI, credentials);
             OzonClient prod = client(OzonEnvironment.PRODUCTION, credentials)) {
            fromLotmi = lotmi.sellerInfoApi().sellerInfo().getCompany().getName();
            fromProd = prod.sellerInfoApi().sellerInfo().getCompany().getName();
        }
        assertNotNull(fromLotmi);
        assertEquals(fromProd, fromLotmi, "两个域名应返回同一卖家");
    }

    /** LOTMI 的类目树接口能返回真实数据。 */
    @Test
    void lotmiReturnsCategoryTree() throws Exception {
        var credentials = OzonSandbox.loadCredentials().orElseThrow();
        try (OzonClient lotmi = client(OzonEnvironment.LOTMI, credentials)) {
            var tree = lotmi.categoryAPIApi().getTree(
                    io.github.syttz.ozon4j.model.categoryapi.V1GetTreeRequest.builder().build());
            assertNotNull(tree, "应返回类目树");
            assertNotNull(tree.getResult(), "应解析出 result");
            assertFalse(tree.getResult().isEmpty(), "类目树不应为空");
        }
    }

    private static OzonClient client(OzonEnvironment env, OzonSandbox.Credentials credentials) {
        return new OzonClientImpl(OzonClientConfig.builder()
                .environment(env)
                .clientId(credentials.clientId())
                .apiKey(credentials.clientSecret())
                .maxRetries(1)
                .build());
    }
}
