package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2FboPosting {

    @JsonProperty("additional_data")
    private List<V2AdditionalDataItem> additionalData;

    @JsonProperty("analytics_data")
    private FboPostingFboPostingAnalyticsData analyticsData;

    /**
     * 取消发货的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private Long cancelReasonId;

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
    private Postingv2FboSinglePostingExternalOrder externalOrder;

    /**
     * 实际送货到货物交货日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("fact_delivery_date")
    private OffsetDateTime factDeliveryDate;

    @JsonProperty("financial_data")
    private V2PostingFinancialDataFBO financialData;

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
     * 如果货物有货物,需要在运输时完成包装.，则为 {@code true}
     */
    @JsonProperty("is_extra_packed")
    private Boolean isExtraPacked;

    /**
     * 如果货物有货物需要在运输时入，则为 {@code true}
     */
    @JsonProperty("is_sealed")
    private Boolean isSealed;

    @JsonProperty("legal_info")
    private V2FboSinglePostingLegalInfo legalInfo;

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
    private List<V2PostingProduct> products;

    /**
     * 发货状态: - {@code awaiting_packaging} 等待包装, - {@code awaiting_deliver} 等待发货, - {@code delivering} 被交付, - {@code delivered} 被交付, - {@code cancelled} 被取消.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 发送的状态: - {@code posting_split_pending}, {@code posting_created}  创建; - {@code posting_packing}  在包装上; - {@code posting_transferring_to_delivery}  送到交付; - {@code posting_on_way_to_city}  在送到交付城市的路上; - {@code posting_returned_to_warehouse}  返回仓库; - {@code posting_transferred_to_courier_service}  送到交付服务; - {@code posting_in_courier_service}  快递员在路上; - {@code posting_on_way_to_pickup_point}  在交付地点的路上; - {@code posting_in_pickup_point}  在交付地点; - {@code posting_delivered}  送到快递员; - {@code posting_received}  在交付地点; - ZZX12X  取名.
     */
    @JsonProperty("substatus")
    private String substatus;
}
