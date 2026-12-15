package io.github.syttz.ozon4j.core.ratelimit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 五种限流算法的行为测试。使用小速率 + 短等待，保证测试总时长可控。
 */
class RateLimiterTest {

    @Test
    @DisplayName("令牌桶：初始满桶，可突发 burst 个")
    void tokenBucketAllowsInitialBurst() {
        var limiter = new TokenBucketRateLimiter(10, 5);
        // 初始 5 个令牌，应立即通过 5 次
        for (int i = 0; i < 5; i++) {
            assertTrue(limiter.tryAcquire(), "第 " + (i + 1) + " 次应成功（初始满桶）");
        }
        assertFalse(limiter.tryAcquire(), "桶空后应立即失败");
    }

    @Test
    @DisplayName("令牌桶：按速率补充，平均速率符合设定")
    void tokenBucketRefillsAtRate() {
        // 20/s，burst=1：每 50ms 补 1 个
        var limiter = new TokenBucketRateLimiter(20, 1);
        assertTrue(limiter.tryAcquire());          // 用掉初始令牌

        long start = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            limiter.acquire();
        }
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;

        // 10 个请求 @ 20/s ≈ 500ms；宽松判断在 350~900ms 之间
        assertTrue(elapsedMs >= 350, "太快了：" + elapsedMs + "ms");
        assertTrue(elapsedMs <= 900, "太慢了：" + elapsedMs + "ms");
    }

    @Test
    @DisplayName("固定窗口：窗口内不超过上限，跨窗口重置")
    void fixedWindowResetsAcrossWindow() throws Exception {
        var limiter = new FixedWindowRateLimiter(3, java.time.Duration.ofMillis(200));

        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire(), "第 4 次应被拒");

        Thread.sleep(250);                          // 等窗口切换
        assertTrue(limiter.tryAcquire(), "新窗口应重新放行");
    }

    @Test
    @DisplayName("滑动窗口：窗口内限制生效，过期后释放")
    void slidingWindowReleasesExpired() throws Exception {
        var limiter = new SlidingWindowRateLimiter(2, java.time.Duration.ofMillis(200));

        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire(), "窗口内第 3 次应被拒");

        Thread.sleep(250);                          // 最早的时间戳过期
        assertTrue(limiter.tryAcquire(), "过期后应可再放行");
    }

    @Test
    @DisplayName("滑动窗口：不会出现边界双倍（对比固定窗口）")
    void slidingWindowHasNoBoundaryDouble() {
        var limiter = new SlidingWindowRateLimiter(2, java.time.Duration.ofMillis(1000));
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
        // 任意时刻往前数 1 秒内都不超过 2 次——因为记录的是精确时间戳
        assertEquals(2, limiter.used());
    }

    @Test
    @DisplayName("漏桶：匀速放行，间隔约等于 1/rate")
    void leakyBucketIsUniform() {
        var limiter = new LeakyBucketRateLimiter(10, 10);   // 每 100ms 一个
        long start = System.nanoTime();
        for (int i = 0; i < 5; i++) {
            limiter.acquire();
        }
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;

        // 5 个请求，间隔 100ms ≈ 400~500ms
        assertTrue(elapsedMs >= 300, "太快了：" + elapsedMs + "ms");
        assertTrue(elapsedMs <= 800, "太慢了：" + elapsedMs + "ms");
    }

    @Test
    @DisplayName("并发限制：同时只能有 N 个")
    void concurrencyLimitsInFlight() throws Exception {
        var limiter = new ConcurrencyRateLimiter(2);

        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire(), "第 3 个并发应被拒");
        assertEquals(0, limiter.available());

        limiter.release();
        assertTrue(limiter.tryAcquire(), "释放后应可再获取");
    }

    @Test
    @DisplayName("并发限制：acquire 会阻塞直到有释放")
    void concurrencyAcquireBlocks() throws Exception {
        var limiter = new ConcurrencyRateLimiter(1);
        limiter.acquire();

        var t = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {
            }
            limiter.release();
        });
        t.start();

        long start = System.nanoTime();
        limiter.acquire();                          // 阻塞 100ms
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        t.join();

        assertTrue(elapsedMs >= 80, "应阻塞约 100ms，实际 " + elapsedMs + "ms");
    }

    @Test
    @DisplayName("工厂方法按算法创建正确的实现")
    void factoryCreatesCorrectType() {
        assertEquals(TokenBucketRateLimiter.class, RateLimit.tokens(10).getClass());
        assertEquals(TokenBucketRateLimiter.class, RateLimit.tokens(10, 5).getClass());
        assertEquals(FixedWindowRateLimiter.class, RateLimit.fixedWindow(10).getClass());
        assertEquals(SlidingWindowRateLimiter.class, RateLimit.slidingWindow(10).getClass());
        assertEquals(LeakyBucketRateLimiter.class, RateLimit.leaky(10).getClass());
        assertEquals(ConcurrencyRateLimiter.class, RateLimit.concurrency(10).getClass());

        for (RateLimitAlgorithm algo : RateLimitAlgorithm.values()) {
            assertNotNullWrapper(RateLimit.of(algo, 10));
        }
    }

    private static void assertNotNullWrapper(RateLimiter limiter) {
        assertTrue(limiter != null, "工厂应返回实例");
    }

    @Test
    @DisplayName("参数校验：非法速率应抛异常")
    void rejectsInvalidPermits() {
        assertThrows(IllegalArgumentException.class, () -> new TokenBucketRateLimiter(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new TokenBucketRateLimiter(10, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new FixedWindowRateLimiter(0, java.time.Duration.ofSeconds(1)));
        assertThrows(IllegalArgumentException.class,
                () -> new SlidingWindowRateLimiter(0, java.time.Duration.ofSeconds(1)));
        assertThrows(IllegalArgumentException.class, () -> new LeakyBucketRateLimiter(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new ConcurrencyRateLimiter(0));
    }

    @Test
    @DisplayName("NONE 实例：不阻塞、总是放行")
    void noneLimiterAlwaysAllows() {
        assertEquals(0, RateLimiter.NONE.acquire());
        assertTrue(RateLimiter.NONE.tryAcquire());
    }

    @Test
    @DisplayName("RateLimitParams：burst 与 window 默认值")
    void paramsDefaults() {
        var params = RateLimitParams.defaults();
        assertEquals(1, params.burst());
        assertEquals(java.time.Duration.ofSeconds(1), params.window());
    }
}
