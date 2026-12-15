package io.github.syttz.ozon4j.core.ratelimit;

import java.time.Duration;

/**
 * <b>固定窗口（Fixed Window）</b>。
 *
 * <p>机制：把时间切成固定长度的窗口（如每秒一个），每个窗口内计数，达到上限后拒绝。
 * 窗口切换时计数归零。</p>
 *
 * <p>缺点：<b>边界双倍</b>——若窗口是 1 秒，在 0.99 秒发 N 个、1.01 秒再发 N 个，
 * 跨窗口的 20ms 里实际发了 2N 个，瞬时速率是设定的两倍。
 * 对 Ozon 这类严格限流的服务可能仍被拒。需要精确控制时用
 * {@link SlidingWindowRateLimiter}。</p>
 */
public final class FixedWindowRateLimiter implements RateLimiter {

    private final int limit;
    private final long windowNanos;
    private long windowStartNanos;
    private int used;

    public FixedWindowRateLimiter(int permitsPerWindow, Duration window) {
        if (permitsPerWindow < 1) {
            throw new IllegalArgumentException("permits 必须 ≥ 1");
        }
        if (window == null || window.isZero() || window.isNegative()) {
            throw new IllegalArgumentException("window 必须为正");
        }
        this.limit = permitsPerWindow;
        this.windowNanos = window.toNanos();
        this.windowStartNanos = System.nanoTime();
    }

    @Override
    public synchronized long acquire() {
        long start = System.nanoTime();
        while (true) {
            rollover();
            if (used < limit) {
                used++;
                return (System.nanoTime() - start) / 1_000_000;
            }
            // 等当前窗口结束
            long remaining = windowNanos - (System.nanoTime() - windowStartNanos);
            if (remaining <= 0) {
                continue;
            }
            try {
                java.util.concurrent.TimeUnit.NANOSECONDS.sleep(remaining);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                used++;
                return (System.nanoTime() - start) / 1_000_000;
            }
        }
    }

    @Override
    public synchronized boolean tryAcquire() {
        rollover();
        if (used < limit) {
            used++;
            return true;
        }
        return false;
    }

    private void rollover() {
        long now = System.nanoTime();
        if (now - windowStartNanos >= windowNanos) {
            windowStartNanos = now;
            used = 0;
        }
    }

    /** 当前窗口剩余名额（测试用）。 */
    synchronized int remaining() {
        rollover();
        return limit - used;
    }
}
