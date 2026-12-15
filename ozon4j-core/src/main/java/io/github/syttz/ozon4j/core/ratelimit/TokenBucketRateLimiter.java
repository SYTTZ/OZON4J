package io.github.syttz.ozon4j.core.ratelimit;

/**
 * <b>令牌桶（Token Bucket）</b>——默认推荐。
 *
 * <p>机制：桶里最多存 {@code burst} 个令牌，以每秒 {@code permits} 个的速率补充。
 * 每个请求消耗一个令牌；没令牌就等待，有令牌立即放行。</p>
 *
 * <p>相比固定窗口更贴近真实服务端限制：允许短时间突发（把桶里的令牌花掉），
 * 但长期平均速率不会超过设定值。实测 Ozon 在 20 req/s 下全部成功，
 * 40 req/s 约三分之一被拒——令牌桶正好匹配这种「允许突发但平均受限」的模型。</p>
 *
 * <p>实现为惰性补充（不用后台线程）：每次 acquire 时按经过的时间算应补多少令牌。</p>
 */
public final class TokenBucketRateLimiter implements RateLimiter {

    private final double permitsPerNano;
    private final int burst;
    private double tokens;
    private long lastRefillNanos;

    public TokenBucketRateLimiter(int permitsPerSecond, int burst) {
        if (permitsPerSecond < 1) {
            throw new IllegalArgumentException("permitsPerSecond 必须 ≥ 1");
        }
        if (burst < 1) {
            throw new IllegalArgumentException("burst 必须 ≥ 1");
        }
        this.permitsPerNano = permitsPerSecond / 1_000_000_000.0;
        this.burst = burst;
        this.tokens = burst;                 // 初始满桶，允许第一次突发
        this.lastRefillNanos = System.nanoTime();
    }

    @Override
    public synchronized long acquire() {
        long start = System.nanoTime();
        refill();
        while (tokens < 1.0) {
            // 需要等足够的 token 补充到 1
            double need = 1.0 - tokens;
            long waitNanos = (long) (need / permitsPerNano);
            if (waitNanos > 0) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.sleep(waitNanos);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            refill();
        }
        tokens -= 1.0;
        return (System.nanoTime() - start) / 1_000_000;
    }

    @Override
    public synchronized boolean tryAcquire() {
        refill();
        if (tokens >= 1.0) {
            tokens -= 1.0;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.nanoTime();
        double added = (now - lastRefillNanos) * permitsPerNano;
        if (added > 0) {
            tokens = Math.min(burst, tokens + added);
            lastRefillNanos = now;
        }
    }

    /** 当前可用令牌数（测试用）。 */
    synchronized double availableTokens() {
        refill();
        return tokens;
    }

}
