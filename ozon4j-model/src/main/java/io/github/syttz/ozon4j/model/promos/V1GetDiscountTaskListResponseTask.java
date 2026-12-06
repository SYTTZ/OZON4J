package io.github.syttz.ozon4j.model.promos;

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
public class V1GetDiscountTaskListResponseTask {

    /**
     * 申请的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 申请的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 申请的终止时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("end_at")
    private OffsetDateTime endAt;

    /**
     * 现在是改变决定的时候了.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("edited_till")
    private OffsetDateTime editedTill;

    /**
     * 申请情况.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 买家的姓名.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 买家对申请的评论.
     */
    @JsonProperty("user_comment")
    private String userComment;

    /**
     * 卖家对申请的评论.
     */
    @JsonProperty("seller_comment")
    private String sellerComment;

    /**
     * 价格按要求.
     */
    @JsonProperty("requested_price")
    private Double requestedPrice;

    /**
     * 价格是很好的.
     */
    @JsonProperty("approved_price")
    private Double approvedPrice;

    /**
     * 商品价格到底是什么?
     */
    @JsonProperty("original_price")
    private Double originalPrice;

    /**
     * 布利的折扣.
     */
    @JsonProperty("discount")
    private Double discount;

    /**
     * 利息可以降低.
     */
    @JsonProperty("discount_percent")
    private Double discountPercent;

    /**
     * 如果不参与股票,该商品的基本价格是Ozon上售出的.
     */
    @JsonProperty("base_price")
    private Double basePrice;

    /**
     * 利息和股票自动使用后的最低价值.
     */
    @JsonProperty("min_auto_price")
    private Double minAutoPrice;

    /**
     * 买家对此商品的前期申请的标识符.
     */
    @JsonProperty("prev_task_id")
    private Long prevTaskId;

    /**
     * 商品是否有价值.
     */
    @JsonProperty("is_damaged")
    private Boolean isDamaged;

    /**
     * 审核日期:查看,批准或拒绝申请.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("moderated_at")
    private OffsetDateTime moderatedAt;

    /**
     * 销售商批准的卢布折扣,如果销售商不批准申请,请传递{@code 0}的值.
     */
    @JsonProperty("approved_discount")
    private Double approvedDiscount;

    /**
     * 如果卖家不赞成,请给{@code 0}的值.
     */
    @JsonProperty("approved_discount_percent")
    private Double approvedDiscountPercent;

    /**
     * 用户是否购买了产品.
     */
    @JsonProperty("is_purchased")
    private Boolean isPurchased;

    /**
     * 如果申请自动调控,{@code true}.
     */
    @JsonProperty("is_auto_moderated")
    private Boolean isAutoModerated;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 处理申请的卖家工的电子邮件地址.
     */
    @JsonProperty("email")
    private String email;

    /**
     * 处理申请的卖家员工姓氏.
     */
    @JsonProperty("last_name")
    private String lastName;

    /**
     * 处理申请的卖家的姓名.
     */
    @JsonProperty("first_name")
    private String firstName;

    /**
     * 处理申请的卖家的姓名.
     */
    @JsonProperty("patronymic")
    private String patronymic;

    /**
     * 货物的最低批量.
     */
    @JsonProperty("approved_quantity_min")
    private Long approvedQuantityMin;

    /**
     * 货物量最大的批准量.
     */
    @JsonProperty("approved_quantity_max")
    private Long approvedQuantityMax;

    /**
     * 要求的商品量最小.
     */
    @JsonProperty("requested_quantity_min")
    private Long requestedQuantityMin;

    /**
     * 要求的商品量最大.
     */
    @JsonProperty("requested_quantity_max")
    private Long requestedQuantityMax;

    /**
     * 报价以区域价格.
     */
    @JsonProperty("requested_price_with_fee")
    private Double requestedPriceWithFee;

    /**
     * 价格是通过的,
     */
    @JsonProperty("approved_price_with_fee")
    private Double approvedPriceWithFee;

    /**
     * 地区的利率.
     */
    @JsonProperty("approved_price_fee_percent")
    private Double approvedPriceFeePercent;
}
