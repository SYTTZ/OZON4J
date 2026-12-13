package io.github.syttz.ozon4j.test;

import java.time.Duration;

/**
 * 全接口扫描的配置。
 *
 * <pre>
 * OzonApiSweeper.builder()
 *         .credentials(OzonSandbox.Credentials.of("12345", "xxxx-..."))
 *         .environment(OzonEnvironment.LOTMI)
 *         .ratePerSecond(20)          // 实测 LOTMI 安全速率约 20/s
 *         .build()
 *         .sweep();
 * </pre>
 *
 * <p>为什么默认 20/s：对 Ozon/LOTMI 实测，20 req/s 全部成功，
 * 40 req/s 有约三分之一被 429 拒绝。见 docs/development.md。</p>
 */
public final class SweepOptions {

    private final String baseUrl;
    private final String clientId;
    private final String apiKey;
    private final int ratePerSecond;
    private final int concurrency;
    private final Duration timeout;
    private final boolean retryOn429;
    private final boolean harvestIds;
    private final ProgressListener listener;

    private SweepOptions(Builder b) {
        this.baseUrl = b.baseUrl;
        this.clientId = b.clientId;
        this.apiKey = b.apiKey;
        this.ratePerSecond = b.ratePerSecond;
        this.concurrency = b.concurrency;
        this.timeout = b.timeout;
        this.retryOn429 = b.retryOn429;
        this.harvestIds = b.harvestIds;
        this.listener = b.listener;
    }

    public String baseUrl() { return baseUrl; }
    public String clientId() { return clientId; }
    public String apiKey() { return apiKey; }
    public int ratePerSecond() { return ratePerSecond; }
    public int concurrency() { return concurrency; }
    public Duration timeout() { return timeout; }

    /** 遇到 429 是否退避 2 秒后重试一次。 */
    public boolean retryOn429() { return retryOn429; }

    /** 是否先用可用接口采集真实 ID（类目、仓库）再填充请求。 */
    public boolean harvestIds() { return harvestIds; }

    public ProgressListener listener() { return listener; }

    public static Builder builder() {
        return new Builder();
    }

    /** 扫描进度回调。 */
    public interface ProgressListener {
        void onProgress(int done, int total, String label, String category);
    }

    public static final class Builder {
        private String baseUrl = "https://api-seller.lotmi.cn";
        private String clientId;
        private String apiKey;
        private int ratePerSecond = 20;
        private int concurrency = 4;
        private Duration timeout = Duration.ofSeconds(30);
        private boolean retryOn429 = true;
        private boolean harvestIds = true;
        private ProgressListener listener = (d, t, l, c) -> { };

        /** 只给凭据，默认连 LOTMI。 */
        public Builder credentials(String clientId, String apiKey) {
            this.clientId = clientId;
            this.apiKey = apiKey;
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /** 每秒最大请求数，默认 20（实测的安全上限）。 */
        public Builder ratePerSecond(int ratePerSecond) {
            if (ratePerSecond < 1) {
                throw new IllegalArgumentException("ratePerSecond 必须 ≥ 1");
            }
            this.ratePerSecond = ratePerSecond;
            return this;
        }

        public Builder concurrency(int concurrency) {
            this.concurrency = Math.max(1, concurrency);
            return this;
        }

        public Builder timeout(Duration timeout) {
            this.timeout = timeout;
            return this;
        }

        public Builder retryOn429(boolean retryOn429) {
            this.retryOn429 = retryOn429;
            return this;
        }

        public Builder harvestIds(boolean harvestIds) {
            this.harvestIds = harvestIds;
            return this;
        }

        public Builder listener(ProgressListener listener) {
            this.listener = listener == null ? (d, t, l, c) -> { } : listener;
            return this;
        }

        public SweepOptions build() {
            if (clientId == null || clientId.isBlank()) {
                throw new IllegalStateException("clientId 不能为空");
            }
            if (apiKey == null || apiKey.isBlank()) {
                throw new IllegalStateException("apiKey 不能为空");
            }
            return new SweepOptions(this);
        }
    }
}
