package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsDecommissionedGoodsResponseItem {

    /**
     * 已支付的赔偿金.
     */
    @JsonProperty("compensation_price")
    private Double compensationPrice;

    @JsonProperty("compensation_type")
    private Analyticsv1AnalyticsDecommissionedGoodsResponseItemCompensationEnum compensationType;

    /**
     * 商品的清单日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date")
    private OffsetDateTime date;

    @JsonProperty("delivery_schema")
    private Analyticsv1AnalyticsDecommissionedGoodsResponseItemDeliverySchemaEnum deliverySchema;

    /**
     * 收费收费.
     */
    @JsonProperty("disposal_fee")
    private Double disposalFee;

    @JsonProperty("dispose_reason")
    private Analyticsv1AnalyticsDecommissionedGoodsResponseItemDisposeReasonEnum disposeReason;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 清算中的商品数量
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
