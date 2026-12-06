package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于发送信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv1GetFbpPostingResponsePosting {

    @JsonProperty("analytics_data")
    private Postingv1GetFbpPostingResponsePostingAnalyticsData analyticsData;

    @JsonProperty("cancellation")
    private Postingv1GetFbpPostingResponsePostingCancellation cancellation;

    @JsonProperty("financial_data")
    private Postingv1GetFbpPostingResponsePostingFinancialData financialData;

    /**
     * 发货开始处理的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("in_process_at")
    private OffsetDateTime inProcessAt;

    /**
     * 订单的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("order_date")
    private OffsetDateTime orderDate;

    /**
     * 发货的订单标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 货物的订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<Postingv1GetFbpPostingResponsePostingProducts> products;

    /**
     * 发射状态.
     */
    @JsonProperty("status")
    private Long status;

    /**
     * 发射的下状态.
     */
    @JsonProperty("substatus")
    private String substatus;

    /**
     * 供货单商的标识符.
     */
    @JsonProperty("tpl_provider_id")
    private Long tplProviderId;
}
