package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv2PostingDigitalListResponsePostings {

    /**
     * 其他参数.
     */
    @JsonProperty("additional_data")
    private List<Postingv2PostingDigitalListResponsePostingsAdditionalData> additionalData;

    @JsonProperty("analytics_data")
    private Postingv2PostingDigitalListResponsePostingsAnalyticsData analyticsData;

    /**
     * 取消发货的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private Long cancelReasonId;

    @JsonProperty("cancellation")
    private Postingv2PostingDigitalListResponsePostingsCancellation cancellation;

    /**
     * 发射的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("external_order")
    private Postingv2PostingDigitalListResponsePostingsExternalOrder externalOrder;

    @JsonProperty("financial_data")
    private Postingv2PostingDigitalListResponsePostingsFinancialData financialData;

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

    @JsonProperty("legal_info")
    private Postingv2PostingDigitalListResponsePostingsLegalInfo legalInfo;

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
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<Postingv2PostingDigitalListResponsePostingsProducts> products;

    /**
     * 发货状态:{@code awaiting_packaging}  等待包装.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 需要传输数字货物代码的时间.使用 [/v1/posting/digital/codes/upload](#operation/UploadPostingCodes) 传输数字货物代码.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("waiting_deadline_for_digital_code")
    private OffsetDateTime waitingDeadlineForDigitalCode;
}
