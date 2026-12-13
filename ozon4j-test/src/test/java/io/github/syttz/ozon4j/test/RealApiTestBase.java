package io.github.syttz.ozon4j.test;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.condition.EnabledIf;

import java.time.Duration;

/**
 * 真实环境测试基类：连真实 Ozon / LOTMI，验证真实业务链路。
 *
 * <p>所有子类都在 {@link #credentialsAvailable()} 为 true 时运行，
 * 未配置凭据时整类跳过，不影响常规构建。</p>
 *
 * <h2>配置凭据</h2>
 * <p>在 {@code ozon4j-test/sandbox.properties} 中填入：</p>
 * <pre>
 * client.id=your-client-id
 * client.secret=your-api-key
 * </pre>
 *
 * <h2>写操作原则</h2>
 * <p>只做<b>可回滚</b>的写操作：创建后立刻删除，测试结束后店铺状态与测试前一致。
 * 不可回滚的操作（改价格、发货、订单状态变更）不在测试范围内。</p>
 */
@EnabledIf("credentialsAvailable")
public abstract class RealApiTestBase {

    protected static OzonClient client;
    protected static OzonEnvironment environment;

    static boolean credentialsAvailable() {
        return OzonSandbox.loadCredentials().isPresent();
    }

    @BeforeAll
    static void openClient() throws Exception {
        var credentials = OzonSandbox.loadCredentials().orElseThrow();
        // 默认连 LOTMI（中国跨境）；需要测全球站时改这里
        environment = OzonEnvironment.LOTMI;
        client = new OzonClientImpl(OzonClientConfig.builder()
                .environment(environment)
                .clientId(credentials.clientId())
                .apiKey(credentials.clientSecret())
                .maxRetries(2)                      // 真实环境偶发限流，允许重试
                .retryBaseMillis(1000)
                .callTimeout(Duration.ofSeconds(60))
                .build());
    }

    @AfterAll
    static void closeClient() {
        if (client != null) {
            client.close();
        }
    }

    /** 当前环境，便于日志输出。 */
    protected static String env() {
        return environment == null ? "未配置" : environment.displayName();
    }
}
