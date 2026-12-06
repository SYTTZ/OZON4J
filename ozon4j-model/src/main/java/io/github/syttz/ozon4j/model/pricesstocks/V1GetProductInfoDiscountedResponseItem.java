package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetProductInfoDiscountedResponseItem {

    /**
     * 关于损伤的原因的评论.
     */
    @JsonProperty("comment_reason_damaged")
    private String commentReasonDamaged;

    /**
     * 商品的状态新或B/U.
     */
    @JsonProperty("condition")
    private String condition;

    /**
     * 货物状况在1到7之间, - 1 是满意的, - 2 是好, - 3 是非常好, - 4 是很好, - 5 7 是新品.
     */
    @JsonProperty("condition_estimation")
    private String conditionEstimation;

    /**
     * 产品的缺陷.
     */
    @JsonProperty("defects")
    private String defects;

    /**
     * 价值商品的SKU.
     */
    @JsonProperty("discounted_sku")
    private Long discountedSku;

    /**
     * 机械损伤的描述.
     */
    @JsonProperty("mechanical_damage")
    private String mechanicalDamage;

    /**
     * 包装损坏的描述.
     */
    @JsonProperty("package_damage")
    private String packageDamage;

    /**
     * 包装的整体性受到损害.
     */
    @JsonProperty("packaging_violation")
    private String packagingViolation;

    /**
     * 损伤的原因.
     */
    @JsonProperty("reason_damaged")
    private String reasonDamaged;

    /**
     * 标志着货物已经修复.
     */
    @JsonProperty("repair")
    private String repair;

    /**
     * 标志着货物不完整.
     */
    @JsonProperty("shortage")
    private String shortage;

    /**
     * 基本商品的 SKU
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品有有效的保证.
     */
    @JsonProperty("warranty_type")
    private String warrantyType;
}
