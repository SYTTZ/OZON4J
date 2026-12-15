package io.github.syttz.ozon4j.core.ratelimit;

/**
 * <b>漏桶（Leaky Bucket）</b>。
 *
 * <p>机制：请求先进桶（队列），然后以固定速率 {@code permits/s} 匀速流出。
 * 与令牌桶的区别：令牌桶允许突发（瞬时可放行 N 个），漏桶让请求排队、均匀放行。</p>
 *
 * <p>适合「要求严格匀速」的场景（如银行 API 的时间片限制）。
 * 对 Ozon 来说令牌桶通常更合适——它允许一定突发。</p>
 *
 * <p>队列满时 {@code acquire()} 会阻塞等待，{@code tryAcquire()} 返回 false。</p>
 */
public final class LeakyBucketRateLimiter implements RateLimiter {

    private final long intervalNanos;      // 两次放行的最小间隔
    private final int capacity;            // 队列容量
    private long nextFreeNanos;            // 下一个许可可用的时刻
    private int waiting;                   // 当前排队数

    public LeakyBucketRateLimiter(int permitsPerSecond, int capacity) {
        if (permitsPerSecond < 1) {
            throw new IllegalArgumentException("permitsPerSecond 必须 ≥ 1");
        }
        this.intervalNanos = 1_000_000_000L / permitsPerSecond;
        this.capacity = capacity > 0 ? capacity : permitsPerSecond;
        this.nextFreeNanos = System.nanoTime();
    }

    @Override
    public synchronized long acquire() {
        long start = System.nanoTime();
        // 占一个位置（超过容量则等）
        while (waiting >= capacity) {
            long wait = Math.max(0, nextFreeNanos - System.nanoTime()) / 1_000_000 + 1;
            try {
                wait(wait);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        waiting++;
        try {
            long now = System.nanoTime();
            long scheduled = Math.max(now, nextFreeNanos);
            nextFreeNanos = scheduled + intervalNanos;
            long sleepNanos = scheduled - now;
            if (sleepNanos > 0) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.sleep(sleepNanos);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        } finally {
            waiting--;
        }
        return (System.nanoTime() - start) / 1_000_000;
    }

    @Override
    public synchronized boolean tryAcquire() {
        long now = System.nanoTime();
        if (now < nextFreeNanos) {
            return false;
        }
        nextFreeNanos = now + intervalNanos;
        return true;
    }

    /** 当前排队数（测试用）。 */
    synchronized int waiting() {
        return waiting;
    }
}
