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
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsDecommissionedGoodsRequestFilter {

    /**
     * 补偿类型: - 无补偿的{@code NO_COMPENSATION} ; - 预先的补偿的{@code PRELIMINARY_COMPENSATION} ;
     */
    @JsonProperty("compensation")
    private List<Analyticsv1AnalyticsDecommissionedGoodsRequestFilterCompensationEnum> compensation;

    /**
     * 报表显示数据的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_from")
    private OffsetDateTime dateFrom;

    /**
     * 报表显示数据的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_to")
    private OffsetDateTime dateTo;

    @JsonProperty("delivery_schema")
    private Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDeliverySchemaEnum deliverySchema;

    /**
     * 清算的原因: - {@code ECONOM_UTILIZATION}  收回 经济; - {@code SELLER_UTILIZATION} 您订购了退货; - {@code MISSED_DEADLINE} 您未按期收回收回款; - {@code MISSED_COURIER_DELIVERY} 您未接受快递员的回款; - {@code PROHIBITED_FOR_SALE} 商品禁止销售; - {@code EXPIRED} 商品的使用期限过期; - {@code DAMAGED_DUE_TO_PACKAGING} 商品包装时损坏; - {@code DAMAGED_BY_CUSTOMER} 商品被买家损坏; - {@code SPILLED_DUE_TO_PACKAGING} 包装时货物流出或醒来; - {@code OZON_DEFECT}  Ozon 错误的婚姻; - {@code OZON_LOSS}  Ozon 错误的损失; - {@code OTHER} 其他原因; - {@code REZON} 未确定; - {@code AUTODISPOSAL_STOCK} 自动利用流出; - {@code RETURNS_AUTO_INVALID} 自动利用返回和废弃不有效商品; - {@code RETURNS_AUTO_VALID} 自动利用返回和废弃有效商品; ,我知道,我知道,我知道,
     */
    @JsonProperty("dispose_reasons")
    private List<Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDisposeReasonEnum> disposeReasons;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 在Ozon系统中的商品标识符
     */
    @JsonProperty("skus")
    private List<Long> skus;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
