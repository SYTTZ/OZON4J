package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class SupplyOrderContentUpdateValidationResponseRejectedItems {

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 商品的标签.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 产品的原始量.
     */
    @JsonProperty("origin_quantity")
    private Integer originQuantity;

    /**
     * 商品的原始量在升中.
     */
    @JsonProperty("origin_total_volume_in_litres")
    private Double originTotalVolumeInLitres;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 产品的拒绝原因: - {@code UNSPECIFIED} 未确定; - {@code UNKNOWN} 未知类型; - {@code OUT_OF_ASSORTMENT} 产品不在供应范围; - {@code INVALID} 产品的不正确数据; - {@code INCOMPATIBLE_WAREHOUSE} 产品不能放在选定的仓库; - {@code EMPTY_BARCODE} 条纹码未显示; - {@code EMPTY_PS_ATTRIBUTE} 未填写强制性属性; - {@code MULTIPLICITY} 产品数量未加倍包装; - {@code NO_PRICE} 价格未显示; - {@code INVALID_ITEM_COUNT_MAX} 超过最大数量; - {@code INVALID_ITEM_COUNT_ZERO} 数量应超过0; - {@code INCOMPATIBLE_SHIPMENT_TYPE} 货物无法用于选择的出货类型; - {@code ECONOM_QUANT_IS_NOT_FROZEN} 关税量子 经济未结冰; - {@code QUANTITY_NOT_MULTIPLE_BY_QUANT} 货物数量不乘数量; - {@code INVALID_QUANT_VALUE} 不正确的量子值; - {@code JEWELRY_FORBIDDEN_FOR_ECONOM} 珠宝产品不适用于经济价格; - {@code NON_UNIQUE_ECONOM_ITEM_IN_REQUEST}  要求中有经济价格的 SKU复制品; - {@code NON_UNIQUE_ECONOM_ITEM_IN_DESTINATION_BUNDLE} 货物装载场中有经济价格的 SKU复制品; - {@code SKU_REJECTED_BY_ACCEPTANCE_RESTRICTIONS} 货物不适用于收取限制; - {@code SKU_WITH_ETTN_REQUIRED_TAG_NOT_ALLOWED} 电子TTN标签的商品不适用于电子TTN标签; - {@code SKU_WITHOUT_ETTN_REQUIRED_TAG_NOT_ALLOWED} 货物不适用于电子TTN标签; - {@code SKU_WITH_TRACEABLE_TAG_NOT_ALLOWED} 可追踪标签的商品不可; - {@code EMPTY_CLUSTER}  没有显示集群; - {@code SKU_IS_RESTRICTED}  货物被禁止供应; - {@code SKU_WITH_UTD_REQUIRED_TAG_NOT_ALLOWED}  具有 UPD标签的商品不可.
     */
    @JsonProperty("rejection_reason")
    private List<RejectedItemsRejectionReasonEnum> rejectionReason;

    @JsonProperty("restrictions")
    private RejectedItemsRestrictions restrictions;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品的量,以升计.
     */
    @JsonProperty("total_volume_in_litres")
    private Double totalVolumeInLitres;
}
