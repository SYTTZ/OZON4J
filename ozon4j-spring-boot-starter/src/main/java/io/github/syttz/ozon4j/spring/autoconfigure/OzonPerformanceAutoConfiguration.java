package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.performance.PerformanceClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Ozon Performance API（营销/广告）自动配置。
 *
 * <p>配置 {@code ozon.performance.client-id} 与 {@code ozon.performance.client-secret}
 * 后即可直接注入 {@link PerformanceClient}：</p>
 *
 * <pre>
 * &#64;Autowired PerformanceClient performance;
 * performance.campaignApi().listCampaigns(null, null, null, 1L, 20L);
 * </pre>
 *
 * <p>注意：Performance 的凭据与 Seller API 的 {@code Client-Id} / {@code Api-Key}
 * <b>不是同一套</b>。</p>
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(PerformanceClient.class)
@EnableConfigurationProperties(OzonPerformanceProperties.class)
public class OzonPerformanceAutoConfiguration {

    /**
     * 只有 {@code ozon.performance.enabled} 不为 false 且提供了凭据时才创建。
     *
     * <p>注意：{@code OzonPerformanceProperties} 本身始终注册，便于用户读取配置。</p>
     */
    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnProperty(prefix = "ozon.performance", name = "enabled", havingValue = "true", matchIfMissing = true)
    public PerformanceClient ozonPerformanceClient(OzonPerformanceProperties properties) {
        return properties.toPerformanceClient();
    }
}
