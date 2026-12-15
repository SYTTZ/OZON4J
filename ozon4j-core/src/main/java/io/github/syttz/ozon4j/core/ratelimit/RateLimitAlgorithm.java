package io.github.syttz.ozon4j.core.ratelimit;

/**
 * 限流算法类型。
 *
 * <table border="1">
 *   <caption>算法对比</caption>
 *   <tr><th>算法</th><th>特点</th><th>适用场景</th></tr>
 *   <tr>
 *     <td>{@link #TOKEN_BUCKET}</td>
 *     <td>允许突发，平均速率受控</td>
 *     <td><b>默认推荐</b>：Ozon 允许短时突发，只要平均不超</td>
 *   </tr>
 *   <tr>
 *     <td>{@link #FIXED_WINDOW}</td>
 *     <td>按固定时间片计数，边界处可能双倍放行</td>
 *     <td>简单场景，对边界不敏感</td>
 *   </tr>
 *   <tr>
 *     <td>{@link #SLIDING_WINDOW}</td>
 *     <td>滑动时间片，无边界双倍问题</td>
 *     <td>更精确的速率控制</td>
 *   </tr>
 *   <tr>
 *     <td>{@link #LEAKY_BUCKET}</td>
 *     <td>匀速流出，严格平滑</td>
 *     <td>需要完全匀速的场景</td>
 *   </tr>
 *   <tr>
 *     <td>{@link #CONCURRENCY}</td>
 *     <td>限制同时进行的请求数</td>
 *     <td>保护连接池/服务端并发</td>
 *   </tr>
 * </table>
 */
public enum RateLimitAlgorithm {

    /** 令牌桶：按速率补充令牌，桶满后可突发。 */
    TOKEN_BUCKET,

    /** 固定窗口：每个时间窗内最多 N 次，窗口切换时重置。 */
    FIXED_WINDOW,

    /** 滑动窗口：保留每个请求的时间戳，任意时刻往前数 N 秒内不超过上限。 */
    SLIDING_WINDOW,

    /** 漏桶：请求排队匀速流出。 */
    LEAKY_BUCKET,

    /** 并发限制：同时进行的请求数不超过 N。 */
    CONCURRENCY
}
