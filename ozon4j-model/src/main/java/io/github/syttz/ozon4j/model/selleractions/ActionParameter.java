package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 股票的设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ActionParameter {

    /**
     * 现在,我们有个地址.
     */
    @JsonProperty("addresses")
    private List<String> addresses;

    @JsonProperty("auto_stop_action_reason")
    private ParameterAutoStopActionReasonEnum autoStopActionReason;

    /**
     * 如果预算过去了,股票就会停下来.
     */
    @JsonProperty("budget")
    private Double budget;

    /**
     * 股票预算的支出.
     */
    @JsonProperty("budget_spent")
    private Double budgetSpent;

    /**
     * 活动结束日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_end")
    private OffsetDateTime dateEnd;

    /**
     * 活动开始日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_start")
    private OffsetDateTime dateStart;

    /**
     * 现在,我们有很多优惠.
     */
    @JsonProperty("discount_levels")
    private List<ParameterDiscountLevels> discountLevels;

    @JsonProperty("discount_type")
    private ActionParameterDiscountTypeEnum discountType;

    /**
     * 如果股票机械师 无利率分期,则会返回分期.
     */
    @JsonProperty("discount_value")
    private Double discountValue;

    /**
     * 如果法律人资产，则为 {@code true}
     */
    @JsonProperty("is_legal_entities_segment")
    private Boolean isLegalEntitiesSegment;

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("min_action_percent")
    private Double minActionPercent;

    /**
     * 订单的价格.
     */
    @JsonProperty("min_order_amount")
    private Double minOrderAmount;

    /**
     * 听众的部分列表.
     */
    @JsonProperty("picked_segments")
    private List<ParameterPickedSegment> pickedSegments;

    @JsonProperty("status")
    private SellerActionsListRequestStatusEnum status;

    /**
     * 股票的名称.
     */
    @JsonProperty("title")
    private String title;

    @JsonProperty("type")
    private SellerActionsListRequestActionTypeEnum type;

    @JsonProperty("voucher_parameters")
    private ActionParameterVoucherParameter voucherParameters;

    /**
     * 库存列表.
     */
    @JsonProperty("warehouses")
    private List<Long> warehouses;
}
