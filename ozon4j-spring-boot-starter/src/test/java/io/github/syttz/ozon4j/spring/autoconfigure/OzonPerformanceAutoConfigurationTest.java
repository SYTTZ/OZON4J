package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Performance API 自动配置测试。
 */
class OzonPerformanceAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(OzonAutoConfiguration.class,
                    OzonPerformanceAutoConfiguration.class));

    /**
     * 合并后的设计：配置 ozon.performance.* 后，同一个 OzonClient 的 performance() 子类型可用
     * （不再有独立的 PerformanceClient bean）。
     */
    @Test
    void performanceIsAvailableThroughUnifiedOzonClient() {
        runner.withPropertyValues(
                        "ozon.client-id=seller-id",
                        "ozon.api-key=seller-key",
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).hasSingleBean(OzonClient.class);
                    var client = context.getBean(OzonClient.class);
                    assertThat(client.performance()).isNotNull();
                    assertThat(client.performance().campaignApi()).isNotNull();
                    // Seller 子类型同时可用
                    assertThat(client.seller()).isNotNull();
                });
    }

    /** 没配 Performance 凭据时：OzonClient 仍可用（Seller），但 performance() 明确报错。 */
    @Test
    void performanceWithoutCredentialsFailsClearly() {
        runner.withPropertyValues("ozon.client-id=seller-id", "ozon.api-key=seller-key")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    var client = context.getBean(OzonClient.class);
                    assertThat(context.getBean(OzonPerformanceProperties.class).getClientId()).isNull();
                    org.assertj.core.api.Assertions.assertThatThrownBy(client::performance)
                            .isInstanceOf(IllegalStateException.class)
                            .hasMessageContaining("performanceClientId");
                });
    }

    @Test
    void disabledByProperty() {
        // enabled=false：不合并 Performance 凭据（OzonClient 的 performance() 仍不可用）
        runner.withPropertyValues(
                        "ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).hasSingleBean(OzonClient.class);
                    org.assertj.core.api.Assertions.assertThatThrownBy(
                                    () -> context.getBean(OzonClient.class).performance())
                            .isInstanceOf(IllegalStateException.class);
                });
    }

    @Test
    void customOzonClientBeanWins() {
        OzonClient custom = (OzonClient) java.lang.reflect.Proxy.newProxyInstance(
                OzonClient.class.getClassLoader(), new Class<?>[]{OzonClient.class}, (proxy, m, args) -> null);
        runner.withPropertyValues(
                        "ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .withBean(OzonClient.class, () -> custom)
                .run(context -> assertThat(context.getBean(OzonClient.class)).isSameAs(custom));
    }

    @Test
    void propertiesBindAllFields() {
        runner.withPropertyValues(
                        "ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.client-id=abc",
                        "ozon.performance.client-secret=def",
                        "ozon.performance.environment=LOTMI",
                        "ozon.performance.http-timeout=15s",
                        "ozon.performance.token-refresh-margin=30s",
                        "ozon.performance.rate-limit-per-second=10",
                        "ozon.performance.rate-limit-burst=3")
                .run(context -> {
                    var p = context.getBean(OzonPerformanceProperties.class);
                    assertThat(p.getClientId()).isEqualTo("abc");
                    assertThat(p.getClientSecret()).isEqualTo("def");
                    assertThat(p.getEnvironment()).isEqualTo(OzonEnvironment.LOTMI);
                    assertThat(p.getHttpTimeout()).isEqualTo(Duration.ofSeconds(15));
                    assertThat(p.getTokenRefreshMargin()).isEqualTo(Duration.ofSeconds(30));
                    assertThat(p.getRateLimitPerSecond()).isEqualTo(10);
                    assertThat(p.getRateLimitBurst()).isEqualTo(3);
                    assertThat(p.resolveBaseUrl()).isEqualTo(io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.LOTMI_BASE_URL);
                });
    }

    @Test
    void defaultBaseUrlIsOzonPerformance() {
        runner.withPropertyValues("ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.enabled=false")
                .run(context -> assertThat(context.getBean(OzonPerformanceProperties.class).resolveBaseUrl())
                        .isEqualTo(io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.OZON_BASE_URL));
    }

    @Test
    void baseUrlOverridesEnvironment() {
        runner.withPropertyValues(
                        "ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.environment=LOTMI",
                        "ozon.performance.base-url=https://custom.example")
                .run(context -> assertThat(context.getBean(OzonPerformanceProperties.class).resolveBaseUrl())
                        .isEqualTo("https://custom.example"));
    }

    @Test
    void sandboxIsRejectedForPerformance() {
        runner.withPropertyValues(
                        "ozon.client-id=seller-id", "ozon.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.environment=SANDBOX")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    var props = context.getBean(OzonPerformanceProperties.class);
                    org.assertj.core.api.Assertions.assertThatThrownBy(props::resolveBaseUrl)
                            .isInstanceOf(IllegalStateException.class)
                            .hasMessageContaining("SANDBOX");
                });
    }

}
