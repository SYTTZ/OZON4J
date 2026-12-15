package io.github.syttz.ozon4j.core.ratelimit;

import java.time.Duration;

/**
 * 限流器：控制请求速率，避免触发 Ozon 的 429。
 *
 * <p>实测 {@code api-seller.lotmi.cn} 的安全速率约 <b>20 req/s</b>，
 * 超过会被拒绝（HTTP 429，{@code {"code":8,"message":"You have reached request rate limit..."}}）。
 * 在客户端做限流可以把失败挡在发送之前。</p>
 *
 * <pre>
 * OzonClientConfig.builder()
 *         .rateLimit(RateLimit.tokens(20))        // 令牌桶，20 req/s
 *         .build();
 * </pre>
 *
 * <p>实现需线程安全：多个线程可能同时调用 {@link #acquire()}。</p>
 */
public interface RateLimiter {

    /**
     * 获取一个执行许可，必要时阻塞等待。
     *
     * @return 实际等待的毫秒数；未等待返回 0
     */
    long acquire();

    /**
     * 尝试立即获取许可，不阻塞。
     *
     * @return 是否获取到
     */
    boolean tryAcquire();

    /** 释放资源（若是后台线程实现的，在此关闭）。 */
    default void close() {
    }

    /**
     * 按算法创建限流器。
     *
     * @param algorithm 算法类型
     * @param permits   每秒许可数（速率）
     * @param params    算法相关参数，见各算法说明
     */
    static RateLimiter create(RateLimitAlgorithm algorithm, int permits, RateLimitParams params) {
        RateLimitParams p = params == null ? RateLimitParams.defaults() : params;
        return switch (algorithm) {
            case TOKEN_BUCKET -> new TokenBucketRateLimiter(permits, p.burst());
            case FIXED_WINDOW -> new FixedWindowRateLimiter(permits, p.window());
            case SLIDING_WINDOW -> new SlidingWindowRateLimiter(permits, p.window());
            case LEAKY_BUCKET -> new LeakyBucketRateLimiter(permits, p.capacity());
            case CONCURRENCY -> new ConcurrencyRateLimiter(permits);
        };
    }

    /** 不限流的实例：acquire 立即返回。 */
    RateLimiter NONE = new RateLimiter() {
        @Override
        public long acquire() {
            return 0;
        }

        @Override
        public boolean tryAcquire() {
            return true;
        }
    };
}
