package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItemsSkuInfo {

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 引用商品的图像.
     */
    @JsonProperty("image_link")
    private String imageLink;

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

    @JsonProperty("price_without_vat")
    private MoneyMoneyPriceWithoutVat priceWithoutVat;

    /**
     * 商品的标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 税收利率.
     */
    @JsonProperty("vat")
    private Double vat;
}
