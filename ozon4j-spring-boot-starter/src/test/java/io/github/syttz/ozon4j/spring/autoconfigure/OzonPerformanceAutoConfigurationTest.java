package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Performance API 配置测试 —— 配置结构：{@code ozon.seller.*} 与 {@code ozon.performance.*} 平级。
 */
class OzonPerformanceAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(OzonAutoConfiguration.class));

    /** 配置了两个子部分后，同一个 OzonClient 的 performance() / seller() 子类型都可用。 */
    @Test
    void performanceIsAvailableThroughUnifiedOzonClient() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=seller-id",
                        "ozon.seller.api-key=seller-key",
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).hasSingleBean(OzonClient.class);
                    var client = context.getBean(OzonClient.class);
                    assertThat(client.performance()).isNotNull();
                    assertThat(client.performance().campaignApi()).isNotNull();
                    assertThat(client.seller()).isNotNull();
                });
    }

    /** 只配 Seller：OzonClient 可用，但 performance() 明确报错。 */
    @Test
    void performanceWithoutCredentialsFailsClearly() {
        runner.withPropertyValues("ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    var client = context.getBean(OzonClient.class);
                    assertThat(context.getBean(OzonProperties.class).getPerformance().getClientId()).isNull();
                    org.assertj.core.api.Assertions.assertThatThrownBy(client::performance)
                            .isInstanceOf(IllegalStateException.class)
                            .hasMessageContaining("performanceClientId");
                });
    }

    @Test
    void disabledByProperty() {
        // enabled=false：不合并 Performance 凭据（OzonClient 的 performance() 仍不可用）
        runner.withPropertyValues(
                        "ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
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
                        "ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .withBean(OzonClient.class, () -> custom)
                .run(context -> assertThat(context.getBean(OzonClient.class)).isSameAs(custom));
    }

    @Test
    void propertiesBindPerformanceSection() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.client-id=abc",
                        "ozon.performance.client-secret=def",
                        "ozon.performance.environment=LOTMI",
                        "ozon.performance.http-timeout=15s",
                        "ozon.performance.token-refresh-margin=30s")
                .run(context -> {
                    OzonPerformanceProperties p = context.getBean(OzonProperties.class).getPerformance();
                    assertThat(p.getClientId()).isEqualTo("abc");
                    assertThat(p.getClientSecret()).isEqualTo("def");
                    assertThat(p.getEnvironment()).isEqualTo(OzonEnvironment.LOTMI);
                    assertThat(p.getHttpTimeout()).isEqualTo(Duration.ofSeconds(15));
                    assertThat(p.getTokenRefreshMargin()).isEqualTo(Duration.ofSeconds(30));
                    assertThat(p.resolveBaseUrl()).isEqualTo(
                            io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.LOTMI_BASE_URL);
                });
    }

    @Test
    void defaultBaseUrlIsOzonPerformance() {
        runner.withPropertyValues("ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
                        "ozon.performance.enabled=false")
                .run(context -> assertThat(context.getBean(OzonProperties.class)
                        .getPerformance().resolveBaseUrl())
                        .isEqualTo(io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.OZON_BASE_URL));
    }

    @Test
    void baseUrlOverridesEnvironment() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.environment=LOTMI",
                        "ozon.performance.base-url=https://custom.example")
                .run(context -> assertThat(context.getBean(OzonProperties.class)
                        .getPerformance().resolveBaseUrl())
                        .isEqualTo("https://custom.example"));
    }

    @Test
    void sandboxIsRejectedForPerformance() {
        runner.withPropertyValues(
                        "ozon.seller.client-id=seller-id", "ozon.seller.api-key=seller-key",
                        "ozon.performance.enabled=false",
                        "ozon.performance.environment=SANDBOX")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    var props = context.getBean(OzonProperties.class).getPerformance();
                    org.assertj.core.api.Assertions.assertThatThrownBy(props::resolveBaseUrl)
                            .isInstanceOf(IllegalStateException.class)
                            .hasMessageContaining("SANDBOX");
                });
    }
}
