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
public class GetDiscountTaskListV2ResponseTask {

    /**
     * 销售商批准的卢布折扣,如果销售商未批准的报价,请传递{@code 0}的值.
     */
    @JsonProperty("approved_discount")
    private Double approvedDiscount;

    /**
     * 价格是很好的.
     */
    @JsonProperty("approved_price")
    private Double approvedPrice;

    /**
     * 货物量最大的批准量.
     */
    @JsonProperty("approved_quantity_max")
    private Long approvedQuantityMax;

    @JsonProperty("auto_moderated_info")
    private TaskAutoModeratedInfo autoModeratedInfo;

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
     * 现在是改变决定的时候了.
     *
     * 格式： YYYY-MM-DD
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
     * 改变决策的时间是几秒钟.
     */
    @JsonProperty("edited_till_duration")
    private Long editedTillDuration;

    /**
     * 处理申请的卖家工的电子邮件地址.
     */
    @JsonProperty("email")
    private String email;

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
     * 申请的终止时间是几秒钟.
     */
    @JsonProperty("end_at_duration")
    private Long endAtDuration;

    /**
     * 处理申请的卖家的姓名.
     */
    @JsonProperty("first_name")
    private String firstName;

    /**
     * 申请的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果调节是自动的，则为 {@code true}
     */
    @JsonProperty("is_auto_moderated")
    private Boolean isAutoModerated;

    /**
     * 处理申请的卖家员工姓氏.
     */
    @JsonProperty("last_name")
    private String lastName;

    /**
     * 利息和股票自动使用后的最低价值.
     */
    @JsonProperty("min_auto_price")
    private Double minAutoPrice;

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
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 商品价格到底是什么?
     */
    @JsonProperty("original_price")
    private Double originalPrice;

    /**
     * 处理申请的卖家的姓名.
     */
    @JsonProperty("patronymic")
    private String patronymic;

    /**
     * 在申请时,用户和卖家的价格差异.
     */
    @JsonProperty("reduction_factor")
    private Double reductionFactor;

    /**
     * 利息可以降低.
     */
    @JsonProperty("requested_discount")
    private Double requestedDiscount;

    /**
     * 价格按要求.
     */
    @JsonProperty("requested_price")
    private Double requestedPrice;

    /**
     * 要求的商品量最大.
     */
    @JsonProperty("requested_quantity_max")
    private Long requestedQuantityMax;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    @JsonProperty("status")
    private GetDiscountTaskListV2ResponseTaskDiscountTaskStatusEnum status;
}
