package io.github.syttz.ozon4j.model.fbosupply;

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
public class SupplyOrderContentUpdateValidationResponseApprovedItems {

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 链接到商品.
     */
    @JsonProperty("item_link")
    private String itemLink;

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
     * 一个包装中的商品数量.
     */
    @JsonProperty("quant")
    private Integer quant;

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
     * 限制一包装的商品数量.
     */
    @JsonProperty("sku_quantity_limit")
    private Integer skuQuantityLimit;

    /**
     * 商品的量,以升计.
     */
    @JsonProperty("total_volume_in_litres")
    private Double totalVolumeInLitres;
}
