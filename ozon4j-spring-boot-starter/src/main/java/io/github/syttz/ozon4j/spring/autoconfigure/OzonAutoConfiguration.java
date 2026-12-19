package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Ozon 客户端自动配置。
 *
 * <p>配置统一分成两个<b>平级</b>的子部分：{@code ozon.seller.*} 与
 * {@code ozon.performance.*}（见 {@link OzonProperties}）。</p>
 *
 * <pre>
 * ozon:
 *   seller:
 *     client-id: "123456"
 *     api-key: "xxxxxxxx"
 *   performance:
 *     client-id: "XYZ@advertising.performance.ozon.ru"
 *     client-secret: "..."
 * </pre>
 *
 * <p>创建单个 {@link OzonClient} bean：</p>
 * <ul>
 *   <li>{@code client.seller()} —— Seller 子类型（58 个领域 Service）</li>
 *   <li>{@code client.performance()} —— Performance 子类型（6 个领域 Service）</li>
 * </ul>
 *
 * <p>两个子部分可单独配置：只配 Seller 时，调用 {@code client.performance()} 会抛出
 * 说明性错误；只配 Performance 时，{@code client.seller()} 也能访问但不保证 Provider
 * 凭据正确。</p>
 *
 * <p>可用 {@code ozon.enabled=false} 关闭自动配置；也可以自己声明一个
 * {@link OzonClient} bean 覆盖。</p>
 */
@AutoConfiguration
@ConditionalOnClass(OzonClient.class)
@ConditionalOnProperty(prefix = "ozon", name = "enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties(OzonProperties.class)
public class OzonAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public OzonClient ozonClient(OzonProperties properties) {
        var seller = properties.getSeller();
        var performance = properties.getPerformance();
        boolean hasSeller = properties.hasSellerCredentials();
        boolean hasPerformance = performance != null
                && performance.getClientId() != null && !performance.getClientId().isBlank()
                && performance.getClientSecret() != null && !performance.getClientSecret().isBlank();
        if (!hasSeller && !hasPerformance) {
            throw new IllegalStateException(
                    "缺少 Ozon 凭据：请在配置中设置 ozon.seller.client-id 与 ozon.seller.api-key"
                            + "（Seller API），或设置 ozon.performance.client-id 与 "
                            + "ozon.performance.client-secret（Performance API），"
                            + "或设置 ozon.enabled=false 关闭 OzonClient 自动装配");
        }
        return new OzonClientImpl(properties.toClientConfig());
    }
}
