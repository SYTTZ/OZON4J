package io.github.syttz.ozon4j.core;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.PerformanceClient;
import io.github.syttz.ozon4j.core.api.SellerClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 统一门面下的两个子类型：{@code seller()} 和 {@code performance()}。
 */
class UnifiedClientTest {

    private static OzonClientConfig sellerOnly() {
        return OzonClientConfig.builder()
                .baseUrl("http://localhost:1")
                .clientId("seller-client-id")
                .apiKey("seller-api-key")
                .build();
    }

    private static OzonClientConfig withPerformance() {
        return OzonClientConfig.builder()
                .baseUrl("http://localhost:1")
                .clientId("seller-client-id")
                .apiKey("seller-api-key")
                .performanceClientId("perf-id")
                .performanceClientSecret("perf-secret")
                .performanceEnvironment(OzonEnvironment.LOTMI)
                .build();
    }

    @Test
    void sellerSubtypeIsAvailable() {
        try (OzonClient client = new OzonClientImpl(sellerOnly())) {
            SellerClient seller = client.seller();
            assertNotNull(seller);
            assertNotNull(seller.sellerInfoApi());
            // 门面已不再直接暴露 Seller 方法，统一走 client.seller()
            assertSame(seller, client.seller());
        }
    }

    @Test
    void sellerSubtypeIsStable() {
        try (OzonClient client = new OzonClientImpl(sellerOnly())) {
            assertSame(client.seller(), client.seller());
        }
    }

    @Test
    void performanceIsLazyAndFailsClearlyWhenNotConfigured() {
        try (OzonClient client = new OzonClientImpl(sellerOnly())) {
            IllegalStateException e = assertThrows(IllegalStateException.class, client::performance);
            assertTrue(e.getMessage().contains("performanceClientId"), "应提示如何配置 Performance 凭据");
        }
    }

    @Test
    void performanceSubtypeIsBuiltWhenConfigured() {
        try (OzonClient client = new OzonClientImpl(withPerformance())) {
            PerformanceClient perf = client.performance();
            assertNotNull(perf);
            assertNotNull(perf.campaignApi());
            assertNotNull(perf.statisticsApi());
            assertNotNull(perf.adApi());
            assertNotNull(perf.productApi());
            assertNotNull(perf.searchPromoApi());
            assertNotNull(perf.vendorApi());
            assertSame(perf, client.performance(), "应缓存，不重复构建");
        }
    }

    @Test
    void performanceBaseUrlResolvesEnvironment() {
        OzonClientConfig lotmi = withPerformance();
        assertEquals("https://api-performance.lotmi.cn", lotmi.resolvePerformanceBaseUrl());

        OzonClientConfig ozon = OzonClientConfig.builder()
                .baseUrl("http://localhost:1").clientId("c").apiKey("k")
                .performanceClientId("p").performanceClientSecret("s")
                .build();
        assertEquals("https://api-performance.ozon.ru", ozon.resolvePerformanceBaseUrl());

        // 显式 baseUrl 优先
        OzonClientConfig custom = OzonClientConfig.builder()
                .baseUrl("http://localhost:1").clientId("c").apiKey("k")
                .performanceClientId("p").performanceClientSecret("s")
                .performanceBaseUrl("https://custom.example/")
                .build();
        assertEquals("https://custom.example", custom.resolvePerformanceBaseUrl());
    }

    @Test
    void hasPerformanceReflectsCredentials() {
        assertTrue(!sellerOnly().hasPerformance());
        assertTrue(withPerformance().hasPerformance());
    }
}
