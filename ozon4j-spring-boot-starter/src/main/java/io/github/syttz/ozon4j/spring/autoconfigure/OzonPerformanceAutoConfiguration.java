package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Ozon Performance API（营销/广告）配置 —— 已并入 {@link OzonClient} 自动配置。
 *
 * <p>从 0.2.4 起，Performance 不是独立 bean，而是同一个 {@link OzonClient} 门面下的
 * 子类型 {@code client.performance()}。配置前缀仍是 {@code ozon.performance.*}：</p>
 *
 * <pre>
 * ozon:
 *   client-id: "seller-client-id"      # Seller
 *   api-key: "seller-api-key"
 *   performance:
 *     client-id: "XYZ@advertising.performance.ozon.ru"
 *     client-secret: "..."
 * </pre>
 *
 * <p>注入 {@link OzonClient} 后：</p>
 *
 * <pre>
 * client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L);
 * </pre>
 *
 * <p>本类只负责注册 {@link OzonPerformanceProperties} 的配置属性绑定；
 * 真正的客户端构建由 {@link OzonAutoConfiguration} 完成（会自动带上 Performance 凭据）。</p>
 *
 * @deprecated 由 {@link OzonAutoConfiguration} 统一处理；保留此类以兼容属性元数据注册。
 */
@Deprecated
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(OzonClient.class)
@EnableConfigurationProperties(OzonPerformanceProperties.class)
public class OzonPerformanceAutoConfiguration {
}
