package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Performance API（营销/广告）真实环境测试 —— 通过统一 {@link OzonClient} 门面的
 * {@code performance()} 子类型调用。
 *
 * <p>凭据来自 {@code ozon4j-test/performance.properties}（已 gitignore）。</p>
 *
 * <p>只做只读调用：限额、活动列表、统计报表列表。</p>
 */
@EnabledIf("credentialsAvailable")
class PerformanceRealTest {

    private static OzonClient client;

    static boolean credentialsAvailable() {
        return loadCredentials() != null;
    }

    private static Properties loadCredentials() {
        for (Path p : new Path[]{
                Path.of("performance.properties"),
                Path.of("ozon4j-test", "performance.properties")}) {
            if (!Files.isRegularFile(p)) {
                continue;
            }
            try (var in = Files.newInputStream(p)) {
                Properties props = new Properties();
                props.load(in);
                if (props.getProperty("client.id") != null && props.getProperty("client.secret") != null) {
                    return props;
                }
            } catch (Exception ignored) {
                // 读取失败则跳过
            }
        }
        return null;
    }

    @BeforeAll
    static void openClient() {
        Properties props = loadCredentials();
        OzonClientConfig config = OzonClientConfig.builder()
                // Seller 凭据占位：本测试只调用 Performance 子类型
                .clientId("test-seller-id")
                .apiKey("test-seller-key")
                .performanceClientId(props.getProperty("client.id").strip())
                .performanceClientSecret(props.getProperty("client.secret").strip())
                .performanceEnvironment(OzonEnvironment.LOTMI)
                .build();
        client = new OzonClientImpl(config);
    }

    @AfterAll
    static void closeClient() {
        if (client != null) {
            client.close();
        }
    }

    @Test
    void limitsAreReadable() throws Exception {
        assertNotNull(client.performance().campaignApi().getLimitsList());
    }

    @Test
    void campaignsListIsReadable() throws Exception {
        assertNotNull(client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L));
    }

    @Test
    void statisticsReportsListIsReadable() throws Exception {
        assertNotNull(client.performance().statisticsApi().listReports(1L, 10L));
    }
}
