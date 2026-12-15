package io.github.syttz.ozon4j.core.ratelimit;

/**
 * 限流配置的便捷入口。
 *
 * <pre>
 * // 最简：令牌桶 20 req/s（实测 LOTMI 安全上限）
 * OzonClientConfig.builder().rateLimit(RateLimit.tokens(20)).build();
 *
 * // 指定算法
 * OzonClientConfig.builder().rateLimit(RateLimit.of(RateLimitAlgorithm.SLIDING_WINDOW, 20)).build();
 *
 * // 允许突发：桶容量 60，平均 20/s
 * OzonClientConfig.builder().rateLimit(RateLimit.tokens(20, 60)).build();
 * </pre>
 */
public final class RateLimit {

    private RateLimit() {
    }

    /** 令牌桶：平均 {@code permitsPerSecond} 每秒，桶容量 1（无突发）。 */
    public static RateLimiter tokens(int permitsPerSecond) {
        return new TokenBucketRateLimiter(permitsPerSecond, 1);
    }

    /** 令牌桶：平均 {@code permitsPerSecond} 每秒，可突发 {@code burst} 个。 */
    public static RateLimiter tokens(int permitsPerSecond, int burst) {
        return new TokenBucketRateLimiter(permitsPerSecond, burst);
    }

    /** 固定窗口：每 1 秒最多 {@code permits} 次。 */
    public static RateLimiter fixedWindow(int permits) {
        return new FixedWindowRateLimiter(permits, java.time.Duration.ofSeconds(1));
    }

    /** 滑动窗口：任意 1 秒内最多 {@code permits} 次。 */
    public static RateLimiter slidingWindow(int permits) {
        return new SlidingWindowRateLimiter(permits, java.time.Duration.ofSeconds(1));
    }

    /** 漏桶：匀速 {@code permitsPerSecond}，队列容量同速率。 */
    public static RateLimiter leaky(int permitsPerSecond) {
        return new LeakyBucketRateLimiter(permitsPerSecond, permitsPerSecond);
    }

    /** 并发限制：最多 {@code maxConcurrent} 个请求同时在飞。 */
    public static RateLimiter concurrency(int maxConcurrent) {
        return new ConcurrencyRateLimiter(maxConcurrent);
    }

    /** 按算法与参数创建。 */
    public static RateLimiter of(RateLimitAlgorithm algorithm, int permits) {
        return RateLimiter.create(algorithm, permits, null);
    }

    /** 按算法、参数对象创建。 */
    public static RateLimiter of(RateLimitAlgorithm algorithm, int permits, RateLimitParams params) {
        return RateLimiter.create(algorithm, permits, params);
    }
}
