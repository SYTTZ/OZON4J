package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Ozon Seller API 自动配置。
 *
 * <p>引入 starter 后，只要在 {@code application.yml} 里配置 {@code ozon.client-id} 与
 * {@code ozon.api-key}，就能直接注入 {@link OzonClient}：</p>
 *
 * <pre>
 * &#64;Autowired OzonClient client;
 * client.fbsApi().postingFbsList(req).thenAccept(r -&gt; ...);
 * </pre>
 *
 * <p>可用 {@code ozon.enabled=false} 关闭自动配置；也可以自己声明一个 {@link OzonClient} bean 覆盖。</p>
 */
@AutoConfiguration
@ConditionalOnClass(OzonClient.class)
@ConditionalOnProperty(prefix = "ozon", name = "enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties(OzonProperties.class)
public class OzonAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public OzonClient ozonClient(OzonProperties properties,
                                 org.springframework.beans.factory.ObjectProvider<OzonPerformanceProperties> perfProps) {
        // 只在同时提供了 client-id 与 api-key 时创建；否则给出清晰错误，而不是让 OkHttp 空指针
        if (isBlank(properties.getClientId()) || isBlank(properties.getApiKey())) {
            throw new IllegalStateException(
                    "缺少 Ozon 凭据：请在配置中设置 ozon.client-id 与 ozon.api-key，"
                            + "或设置 ozon.enabled=false 关闭 OzonClient 自动装配");
        }
        var config = properties.toClientConfig();
        // 若配置了 ozon.performance.*，把 Performance 凭据合并进同一个 OzonClient：
        // 之后可用 client.performance() 调营销接口。
        OzonPerformanceProperties perf = perfProps.getIfAvailable();
        if (perf != null && perf.isEnabled()
                && oh(perf.getClientId()) && oh(perf.getClientSecret())) {
            config = OzonClientConfig.builder()
                    .clientId(config.getClientId()).apiKey(config.getApiKey())
                    .baseUrl(config.getBaseUrl())
                    .callTimeout(config.getCallTimeout())
                    .maxRetries(config.getMaxRetries())
                    .retryBaseMillis(config.getRetryBaseMillis())
                    .httpClientKind(config.getHttpClientKind())
                    .accessToken(config.getAccessToken())
                    .tokenSupplier(config.getTokenSupplier())
                    .rateLimit(config.getRateLimiter())
                    .performanceClientId(perf.getClientId())
                    .performanceClientSecret(perf.getClientSecret())
                    .performanceBaseUrl(perf.resolveBaseUrl())
                    .performanceHttpTimeout(perf.getHttpTimeout())
                    .performanceTokenRefreshMargin(perf.getTokenRefreshMargin())
                    .build();
        }
        // 具体 HTTP 实现（JDK / OkHttp）由 ozon.http-client 决定
        return new OzonClientImpl(config);
    }

    private static boolean oh(String s) {
        return s != null && !s.isBlank();
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
