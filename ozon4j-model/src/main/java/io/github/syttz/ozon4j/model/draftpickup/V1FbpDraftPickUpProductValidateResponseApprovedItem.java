package io.github.syttz.ozon4j.model.draftpickup;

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
public class V1FbpDraftPickUpProductValidateResponseApprovedItem {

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
