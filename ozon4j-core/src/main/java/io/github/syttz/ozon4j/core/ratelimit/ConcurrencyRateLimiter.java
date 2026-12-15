package io.github.syttz.ozon4j.core.ratelimit;

import java.util.concurrent.Semaphore;

/**
 * <b>并发限制（Concurrency）</b>。
 *
 * <p>限制「同时进行的请求数」而不是速率。适合保护服务端并发或连接池，
 * 与速率型限流可以叠加使用。</p>
 *
 * <p>与其它算法的区别：它不管每秒多少次，只管同一时刻有几个请求在飞。
 * 若每个请求耗时 100ms、并发限制 10，等效速率约 100 req/s，但耗时波动时速率也会变。</p>
 */
public final class ConcurrencyRateLimiter implements RateLimiter {

    private final Semaphore permits;
    private final int limit;

    public ConcurrencyRateLimiter(int maxConcurrent) {
        if (maxConcurrent < 1) {
            throw new IllegalArgumentException("maxConcurrent 必须 ≥ 1");
        }
        this.limit = maxConcurrent;
        this.permits = new Semaphore(maxConcurrent, true);   // 公平锁，避免饥饿
    }

    @Override
    public long acquire() {
        long start = System.nanoTime();
        try {
            permits.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return (System.nanoTime() - start) / 1_000_000;
    }

    @Override
    public boolean tryAcquire() {
        return permits.tryAcquire();
    }

    /** 释放一个并发名额——请求结束后调用。 */
    public void release() {
        permits.release();
    }

    /** 当前可用名额（测试用）。 */
    int available() {
        return permits.availablePermits();
    }

    /** 并发上限。 */
    public int limit() {
        return limit;
    }
}
