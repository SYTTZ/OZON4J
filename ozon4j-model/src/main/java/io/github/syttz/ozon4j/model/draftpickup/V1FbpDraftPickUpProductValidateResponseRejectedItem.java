package io.github.syttz.ozon4j.model.draftpickup;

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
public class V1FbpDraftPickUpProductValidateResponseRejectedItem {

    /**
     * 编码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 引用商品的图像.
     */
    @JsonProperty("icon_name")
    private String iconName;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 商品的产品在卖家系统中.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 偏离原因: - {@code BUNDLE_ITEM_ERROR_UNSPECIFIED} 未确定; - {@code OUT_OF_ASSORTMENT} 商品未找到; - {@code INVALID} 商品未创建; - {@code INCOMPATIBLE_WAREHOUSE} 仓库的身份识别错误; - {@code INVALID_BARCODE} 未显示条纹码; - {@code MULTIPLICITY} 商品数量未乘以所需的批量; - {@code NO_PRICE} 未显示价格; - {@code BANNED} 商品未可供出售或供应到所选仓库; - {@code ZERO_QUANTITY} 货物数量为0; - {@code QUANTITY_GREATER_THEN_MAX} 一 SKU的货物数量超过最大值; - {@code NO_SALES} 货物没有销售超过60天; - {@code SURPLUS} 货物在仓库上足以90天; - {@code AVAILABILITY_IS_EMPTY} 没有有关货物可用性的信息.
     *
     * 默认值：BUNDLE_ITEM_ERROR_UNSPECIFIED
     */
    @JsonProperty("rejection_reasons")
    private List<io.github.syttz.ozon4j.model.draftdirect.V1BundleItemErrorEnum> rejectionReasons;

    /**
     * 商品标识符  SKU
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品的量.
     */
    @JsonProperty("volume")
    private Double volume;
}
