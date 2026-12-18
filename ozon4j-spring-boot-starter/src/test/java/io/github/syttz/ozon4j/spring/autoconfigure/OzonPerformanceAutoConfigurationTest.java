package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.performance.PerformanceClient;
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
            .withConfiguration(AutoConfigurations.of(OzonPerformanceAutoConfiguration.class));

    /** 模拟：只关心自动配置有没有注册，不关心 Client 内部是否真的发请求。 */
    @Test
    void createsClientWhenCredentialsPresent() {
        runner.withPropertyValues(
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .run(context -> {
                    assertThat(context).hasSingleBean(PerformanceClient.class);
                    assertThat(context).hasSingleBean(OzonPerformanceProperties.class);
                });
    }

    @Test
    void failsClearlyWhenCredentialsMissing() {
        // 什么都没配：enabled 默认为 true，但凭据缺失 → 启动失败并给出指引
        runner.run(context -> {
            assertThat(context).hasFailed();
            assertThat(context.getStartupFailure())
                    .rootCause()
                    .hasMessageContaining("ozon.performance.client-id")
                    .hasMessageContaining("ozon.performance.client-secret");
        });
    }

    @Test
    void disabledByProperty() {
        runner.withPropertyValues("ozon.performance.enabled=false")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).doesNotHaveBean(PerformanceClient.class);
                });
    }

    @Test
    void customBeanWins() {
        // PerformanceClient 是 final 类，不能动态代理；用真实实例验证 @ConditionalOnMissingBean 生效
        PerformanceClient custom = PerformanceClient.builder()
                .clientId("custom-id")
                .clientSecret("custom-secret")
                .build();
        runner.withPropertyValues(
                        "ozon.performance.client-id=perf-id",
                        "ozon.performance.client-secret=perf-secret")
                .withBean(PerformanceClient.class, () -> custom)
                .run(context -> assertThat(context.getBean(PerformanceClient.class)).isSameAs(custom));
    }

    @Test
    void propertiesBindAllFields() {
        runner.withPropertyValues(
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
                    assertThat(p.resolveBaseUrl()).isEqualTo(PerformanceClient.LOTMI_BASE_URL);
                });
    }

    @Test
    void defaultBaseUrlIsOzonPerformance() {
        runner.withPropertyValues("ozon.performance.enabled=false")
                .run(context -> assertThat(context.getBean(OzonPerformanceProperties.class).resolveBaseUrl())
                        .isEqualTo(PerformanceClient.OZON_BASE_URL));
    }

    @Test
    void baseUrlOverridesEnvironment() {
        runner.withPropertyValues(
                        "ozon.performance.enabled=false",
                        "ozon.performance.environment=LOTMI",
                        "ozon.performance.base-url=https://custom.example")
                .run(context -> assertThat(context.getBean(OzonPerformanceProperties.class).resolveBaseUrl())
                        .isEqualTo("https://custom.example"));
    }

    @Test
    void sandboxIsRejectedForPerformance() {
        runner.withPropertyValues(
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
