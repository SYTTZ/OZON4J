package io.github.syttz.ozon4j.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link OzonApiSweeper} 的测试。
 *
 * <p>绝大部分用例是纯逻辑测试（不联网）。最后一个真实扫描需要凭据，
 * 未配置时自动跳过。</p>
 */
class OzonApiSweeperTest {

    @Test
    void builderRequiresCredentials() {
        assertThrows(IllegalStateException.class, () -> SweepOptions.builder().build());
        assertThrows(IllegalStateException.class,
                () -> SweepOptions.builder().credentials("1", "").build());
    }

    @Test
    void defaultRateMatchesMeasuredSafeLimit() {
        var options = SweepOptions.builder().credentials("1", "2").build();
        // 实测 LOTMI 20 req/s 全部成功，40 req/s 约三分之一 429
        assertEquals(20, options.ratePerSecond());
        assertTrue(options.retryOn429(), "默认应对 429 退避重试");
        assertTrue(options.harvestIds(), "默认应采集真实 ID");
    }

    @Test
    void rejectsInvalidRate() {
        assertThrows(IllegalArgumentException.class,
                () -> SweepOptions.builder().ratePerSecond(0));
    }

    @Test
    void progressListenerDefaultsToNoop() {
        var options = SweepOptions.builder().credentials("1", "2").build();
        assertNotNull(options.listener());
        // 不应抛异常
        options.listener().onProgress(0, 0, "x", "OK");
    }

    /**
     * 真实全接口扫描。需要凭据（sandbox.properties 或环境变量），否则跳过。
     *
     * <p>这是慢测试（约 25 秒 @ 20 req/s），只在显式配置凭据时运行。</p>
     */
    @EnabledIf("credentialsAvailable")
    @Test
    void sweepRealApi() throws Exception {
        var creds = OzonSandbox.loadCredentials().orElseThrow();

        var result = OzonApiSweeper.of(OzonApiSweeper.builder()
                .credentials(creds.clientId(), creds.clientSecret())
                .baseUrl("https://api-seller.lotmi.cn")
                .ratePerSecond(20)
                .build())
                .sweep();

        assertTrue(result.total() > 400, "应扫到 400+ 个方法，实际 " + result.total());
        assertEquals(result.total(),
                result.categories().values().stream().mapToInt(java.util.List::size).sum(),
                "所有方法都应被归类");

        // 至少要有一些接口真的调通了，否则说明凭据或网络有问题
        assertTrue(result.count("OK") > 0,
                "应有接口调通；实际分类：\n" + result.summary());

        // 已知下线的接口应被识别为 GONE_404 而非其他错误
        assertFalse(result.byCategory("GONE_404").isEmpty(),
                "应识别出已知的下线接口\n" + result.summary());

        System.out.println(result.summary());
    }

    static boolean credentialsAvailable() {
        return OzonSandbox.loadCredentials().isPresent();
    }
}
