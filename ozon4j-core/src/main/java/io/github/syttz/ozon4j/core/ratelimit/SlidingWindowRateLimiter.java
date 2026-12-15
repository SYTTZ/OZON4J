package io.github.syttz.ozon4j.core.ratelimit;

import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * <b>滑动窗口（Sliding Window Log）</b>。
 *
 * <p>机制：记录每个请求的时间戳，任意时刻往前数一个窗口长度，里面的请求数不能超过上限。
 * 相比固定窗口没有「边界双倍」问题。</p>
 *
 * <p>代价是内存：每个窗口内要保存 N 个时间戳。对 20 req/s 这类低速率完全可接受。</p>
 */
public final class SlidingWindowRateLimiter implements RateLimiter {

    private final int limit;
    private final long windowNanos;
    /** 已放行请求的时间戳（纳秒），头部最旧。 */
    private final Deque<Long> timestamps = new ArrayDeque<>();

    public SlidingWindowRateLimiter(int permitsPerWindow, Duration window) {
        if (permitsPerWindow < 1) {
            throw new IllegalArgumentException("permits 必须 ≥ 1");
        }
        if (window == null || window.isZero() || window.isNegative()) {
            throw new IllegalArgumentException("window 必须为正");
        }
        this.limit = permitsPerWindow;
        this.windowNanos = window.toNanos();
    }

    @Override
    public synchronized long acquire() {
        long start = System.nanoTime();
        while (true) {
            evictExpired();
            if (timestamps.size() < limit) {
                timestamps.addLast(System.nanoTime());
                return (System.nanoTime() - start) / 1_000_000;
            }
            // 等最旧的那个时间戳过期
            long oldest = timestamps.peekFirst();
            long waitNanos = oldest + windowNanos - System.nanoTime();
            if (waitNanos <= 0) {
                continue;
            }
            try {
                java.util.concurrent.TimeUnit.NANOSECONDS.sleep(waitNanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                timestamps.addLast(System.nanoTime());
                return (System.nanoTime() - start) / 1_000_000;
            }
        }
    }

    @Override
    public synchronized boolean tryAcquire() {
        evictExpired();
        if (timestamps.size() < limit) {
            timestamps.addLast(System.nanoTime());
            return true;
        }
        return false;
    }

    private void evictExpired() {
        long cutoff = System.nanoTime() - windowNanos;
        while (!timestamps.isEmpty() && timestamps.peekFirst() < cutoff) {
            timestamps.pollFirst();
        }
    }

    /** 窗口内已用名额（测试用）。 */
    synchronized int used() {
        evictExpired();
        return timestamps.size();
    }
}
