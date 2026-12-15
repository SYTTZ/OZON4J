package io.github.syttz.ozon4j.core.ratelimit;

import java.time.Duration;

/**
 * 限流算法的参数（各算法用其中一部分）。
 *
 * <p>用参数对象而非多个重载，避免「令牌桶的 burst 和滑动窗口的 window 混在一起」的困惑。</p>
 */
public final class RateLimitParams {

    private final int burst;
    private final Duration window;
    private final int capacity;
    private final Duration maxWait;

    private RateLimitParams(Builder b) {
        this.burst = b.burst;
        this.window = b.window;
        this.capacity = b.capacity;
        this.maxWait = b.maxWait;
    }

    /** 令牌桶/漏桶的桶容量（决定可突发多少）。默认 1（严格按速率）。 */
    public int burst() {
        return burst;
    }

    /** 固定/滑动窗口的时间长度。默认 1 秒。 */
    public Duration window() {
        return window;
    }

    /** 漏桶的队列容量。默认与 rate 相同。 */
    public int capacity() {
        return capacity;
    }

    /** 单次 acquire 最多等待多久；超时抛异常。0 表示不限。 */
    public Duration maxWait() {
        return maxWait;
    }

    public static RateLimitParams defaults() {
        return builder().build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private int burst = 1;
        private Duration window = Duration.ofSeconds(1);
        private int capacity = 0;
        private Duration maxWait = Duration.ZERO;

        /** 令牌桶允许的突发响应数（桶容量）。 */
        public Builder burst(int burst) {
            if (burst < 1) {
                throw new IllegalArgumentException("burst 必须 ≥ 1");
            }
            this.burst = burst;
            return this;
        }

        /** 固定/滑动窗口的时间长度。 */
        public Builder window(Duration window) {
            if (window == null || window.isNegative() || window.isZero()) {
                throw new IllegalArgumentException("window 必须为正");
            }
            this.window = window;
            return this;
        }

        /** 漏桶队列容量。 */
        public Builder capacity(int capacity) {
            this.capacity = Math.max(0, capacity);
            return this;
        }

        /** 单次 acquire 的最长等待时间。 */
        public Builder maxWait(Duration maxWait) {
            this.maxWait = maxWait == null ? Duration.ZERO : maxWait;
            return this;
        }

        public RateLimitParams build() {
            return new RateLimitParams(this);
        }
    }
}
