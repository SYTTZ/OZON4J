package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 自动配置测试：用 ApplicationContextRunner 覆盖各种配置组合。
 *
 * <p>配置结构：{@code ozon.seller.*} 与 {@code ozon.performance.*} 平级。</p>
 */
class OzonAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(OzonAutoConfiguration.class));

    @Test
    void createsClientWhenSellerCredentialsPresent() {
        runner.withPropertyValues("ozon.seller.client-id=123", "ozon.seller.api-key=abc")
                .run(context -> {
                    assertThat(context).hasSingleBean(OzonClient.class);
                    // Seller 子服务已就绪
                    assertThat(context.getBean(OzonClient.class).fbsApi()).isNotNull();
                    assertThat(context.getBean(OzonClient.class).seller()).isNotNull();
                });
    }

    @Test
    void failsClearlyWhenNoCredentialsAtAll() {
        runner.run(context -> {
            assertThat(context).hasFailed();
            assertThat(context.getStartupFailure())
                    .rootCause()
                    .hasMessageContaining("ozon.seller.client-id")
                    .hasMessageContaining("ozon.seller.api-key")
                    .hasMessageContaining("ozon.performance.client-id");
        });
    }

    @Test
    void disabledByProperty() {
        runner.withPropertyValues("ozon.enabled=false")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).doesNotHaveBean(OzonClient.class);
                });
    }

    @Test
    void customClientBeanWins() {
        // 用户自己声明 OzonClient 时，自动配置应退让（@ConditionalOnMissingBean）
        OzonClient custom = proxyOf(OzonClient.class);
        runner.withPropertyValues("ozon.seller.client-id=123", "ozon.seller.api-key=abc")
                .withBean(OzonClient.class, () -> custom)
                .run(context -> assertThat(context.getBean(OzonClient.class)).isSameAs(custom));
    }

    /** 用 JDK 动态代理造一个 OzonClient 桩，避免依赖 mockito。 */
    @SuppressWarnings("unchecked")
    private static <T> T proxyOf(Class<T> type) {
        return (T) java.lang.reflect.Proxy.newProxyInstance(
                type.getClassLoader(), new Class<?>[]{type}, (proxy, method, args) -> null);
    }

    @Test
    void propertiesBindSellerSectionAndCommonDefaults() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=1",
                        "ozon.seller.api-key=2",
                        "ozon.seller.base-url=https://example.test/",
                        "ozon.call-timeout=10s",
                        "ozon.max-retries=3",
                        "ozon.retry-base-millis=250")
                .run(context -> {
                    OzonProperties props = context.getBean(OzonProperties.class);
                    assertThat(props.getSeller().getClientId()).isEqualTo("1");
                    assertThat(props.getSeller().getBaseUrl()).isEqualTo("https://example.test/");
                    assertThat(props.getCallTimeout()).isEqualTo(Duration.ofSeconds(10));
                    assertThat(props.getMaxRetries()).isEqualTo(3);
                    assertThat(props.getRetryBaseMillis()).isEqualTo(250);

                    // 转成 core 配置时去掉末尾斜杠
                    var config = props.toClientConfig();
                    assertThat(config.getBaseUrl()).isEqualTo("https://example.test");
                    assertThat(config.getMaxRetries()).isEqualTo(3);
                    assertThat(config.getHttpClientKind()).isEqualTo(io.github.syttz.ozon4j.core.http.HttpClientKind.JDK_HTTP);
                });
    }

    @Test
    void httpClientKindDefaultsToJdkAndCanBeOverridden() {
        runner.withPropertyValues("ozon.seller.client-id=1", "ozon.seller.api-key=2")
                .run(context -> assertThat(context.getBean(OzonProperties.class).getHttpClientKind())
                        .isEqualTo(io.github.syttz.ozon4j.core.http.HttpClientKind.JDK_HTTP));

        runner.withPropertyValues("ozon.seller.client-id=1", "ozon.seller.api-key=2", "ozon.http-client=OK_HTTP")
                .run(context -> {
                    assertThat(context.getBean(OzonProperties.class).getHttpClientKind())
                            .isEqualTo(io.github.syttz.ozon4j.core.http.HttpClientKind.OK_HTTP);
                    assertThat(context.getBean(OzonProperties.class).toClientConfig().getHttpClientKind())
                            .isEqualTo(io.github.syttz.ozon4j.core.http.HttpClientKind.OK_HTTP);
                });
    }

    @Test
    void rateLimitIsOptionalAndWired() {
        // 不配 rateLimitPerSecond 时：不限流
        runner.withPropertyValues("ozon.seller.client-id=1", "ozon.seller.api-key=2")
                .run(context -> assertThat(context.getBean(OzonProperties.class)
                        .toClientConfig().getRateLimiter()).isNull());

        // 配了：令牌桶
        runner.withPropertyValues(
                        "ozon.seller.client-id=1", "ozon.seller.api-key=2",
                        "ozon.rate-limit-per-second=20",
                        "ozon.rate-limit-burst=5")
                .run(context -> {
                    var config = context.getBean(OzonProperties.class).toClientConfig();
                    assertThat(config.getRateLimiter()).isNotNull();
                    assertThat(config.getRateLimiter())
                            .isInstanceOf(io.github.syttz.ozon4j.core.ratelimit.TokenBucketRateLimiter.class);
                });
    }

    @Test
    void rateLimitAlgorithmCanBeSwitched() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=1", "ozon.seller.api-key=2",
                        "ozon.rate-limit-per-second=10",
                        "ozon.rate-limit-algorithm=SLIDING_WINDOW")
                .run(context -> assertThat(context.getBean(OzonProperties.class)
                        .toClientConfig().getRateLimiter())
                        .isInstanceOf(io.github.syttz.ozon4j.core.ratelimit.SlidingWindowRateLimiter.class));
    }

    @Test
    void performanceOnlyConfigurationWorks() {
        // 只配 Performance：也应该能创建 OzonClient（Seller 用空凭据占位）
        runner.withPropertyValues(
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).hasSingleBean(OzonClient.class);
                    assertThat(context.getBean(OzonClient.class).performance()).isNotNull();
                });
    }
}
