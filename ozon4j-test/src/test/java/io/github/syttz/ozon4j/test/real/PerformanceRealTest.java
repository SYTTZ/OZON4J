package io.github.syttz.ozon4j.test.real;

import io.github.syttz.ozon4j.performance.PerformanceClient;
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
 * Performance API（营销/广告）真实环境测试。
 *
 * <p>凭据来自 {@code ozon4j-test/performance.properties}（已 gitignore）：
 * {@code client.id} / {@code client.secret}（Performance 自己的凭据，
 * 与 Seller 的 Client-Id / Api-Key 不是同一套）。</p>
 *
 * <p>只做只读调用：令牌获取、限价、活动列表。写操作（创建活动、改价等）
 * 不会在测试里自动执行。</p>
 */
@EnabledIf("credentialsAvailable")
class PerformanceRealTest {

    private static PerformanceClient client;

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
        client = PerformanceClient.builder()
                .clientId(props.getProperty("client.id").strip())
                .clientSecret(props.getProperty("client.secret").strip())
                .build();
    }

    @AfterAll
    static void closeClient() {
        if (client != null) {
            client.close();
        }
    }

    @Test
    void tokenIsFetchedAndCached() {
        String token = client.token();
        assertNotNull(token);
        assertTrue(token.length() > 20, "应拿到 JWT 形态的令牌");
        // 第二次调用应命中缓存（同一个令牌对象/same string）
        assertTrue(token.equals(client.token()), "令牌在有效期内应被复用");
    }

    @Test
    void limitsAreReadable() throws Exception {
        assertNotNull(client.campaignApi().getLimitsList());
    }

    @Test
    void campaignsListIsReadable() throws Exception {
        assertNotNull(client.campaignApi().listCampaigns(null, null, null, 1L, 20L));
    }
}
