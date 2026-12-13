package io.github.syttz.ozon4j.core.config;

/**
 * 预置的 Ozon API 环境地址。
 *
 * <p>Ozon 有三套可用的 API 端点，<b>接口契约完全一致</b>（同样的路径、认证头
 * {@code Client-Id} + {@code Api-Key}、同样的 {@code {\"code\":N,...}} 错误体），
 * 只是面向的地区与用途不同，因此切换环境只需换 {@code baseUrl}。</p>
 *
 * <table border="1">
 *   <caption>环境对照</caption>
 *   <tr><th>枚举</th><th>地址</th><th>用途</th></tr>
 *   <tr><td>{@link #OZON}</td><td>api-seller.ozon.ru</td><td>Ozon 全球站</td></tr>
 *   <tr><td>{@link #LOTMI}</td><td>api-seller.lotmi.cn</td><td><b>LOTMI</b>：Ozon 面向中国的跨境平台</td></tr>
 *   <tr><td>{@link #SANDBOX}</td><td>api-seller-sandbox.ozon.ru</td><td>全球站沙箱，用于测试</td></tr>
 * </table>
 *
 * <pre>
 * // 默认就是 Ozon 全球站；要连 LOTMI（中国跨境）时：
 * OzonClientConfig.builder()
 *         .environment(OzonEnvironment.LOTMI)     // 等价于 .baseUrl(OzonEnvironment.LOTMI.url())
 *         .clientId("...").apiKey("...")
 *         .build();
 * </pre>
 *
 * <p><b>凭据通用</b>：同一组 Client-Id / Api-Key 在生产与 LOTMI 域名上都能用
 * （实测同一中国跨境卖家账户在两个域名返回相同数据）。沙箱凭据则需单独申请。</p>
 */
public enum OzonEnvironment {

    /** Ozon 全球站生产环境。 */
    OZON("https://api-seller.ozon.ru", "Ozon 全球站"),

    /** LOTMI：Ozon 面向中国的跨境平台。 */
    LOTMI("https://api-seller.lotmi.cn", "LOTMI 中国跨境平台"),

    /**
     * 全球站沙箱。
     *
     * <p>沙箱前置了人机校验（{@code __rr}），普通 HTTP 客户端可能收到 307。
     * 集成测试见 {@code OzonSandbox}。</p>
     */
    SANDBOX("https://api-seller-sandbox.ozon.ru", "Ozon 沙箱");

    private final String url;
    private final String displayName;

    OzonEnvironment(String url, String displayName) {
        this.url = url;
        this.displayName = displayName;
    }

    /** 该环境的 API 根地址。 */
    public String url() {
        return url;
    }

    /** 便于日志输出的名称。 */
    public String displayName() {
        return displayName;
    }

    /** 按地址反查环境；不匹配任何预置环境时返回 {@link #OZON}。 */
    public static OzonEnvironment fromUrl(String url) {
        if (url != null) {
            String normalized = url.strip();
            while (normalized.endsWith("/")) {
                normalized = normalized.substring(0, normalized.length() - 1);
            }
            for (OzonEnvironment env : values()) {
                if (env.url.equalsIgnoreCase(normalized)) {
                    return env;
                }
            }
        }
        return OZON;
    }

    /**
     * 兼容别名，等同 {@link #OZON}。
     *
     * <p>0.2.1 里这个名字叫 {@code PRODUCTION}，但它实际指的是 Ozon 全球站
     * （与 LOTMI、沙箱并列），叫 {@code OZON} 更准确，故 0.2.2 起改名。
     * 保留此别名以免使用者的旧代码编译失败。</p>
     *
     * @deprecated 用 {@link #OZON} 代替
     */
    @Deprecated
    public static final OzonEnvironment PRODUCTION = OZON;

    @Override
    public String toString() {
        return name() + "(" + url + ")";
    }
}
