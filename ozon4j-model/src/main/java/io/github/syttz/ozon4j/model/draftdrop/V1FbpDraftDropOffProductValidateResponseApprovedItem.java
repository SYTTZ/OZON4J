package io.github.syttz.ozon4j.model.draftdrop;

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
public class V1FbpDraftDropOffProductValidateResponseApprovedItem {

    /**
     * 商品的条码.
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
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品的量.
     */
    @JsonProperty("volume")
    private Double volume;
}
