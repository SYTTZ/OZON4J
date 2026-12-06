package io.github.syttz.ozon4j.model.betamethod;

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
public class Postingv1GetFbpPostingResponsePostingProducts {

    /**
     * 如果有一个IMEI，则为 {@code true}
     */
    @JsonProperty("has_imei")
    private Boolean hasImei;

    @JsonProperty("marketplace_seller_price")
    private io.github.syttz.ozon4j.model.promos.MoneyMoneyFBPget marketplaceSellerPrice;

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
     * 标本的最大重量.
     */
    @JsonProperty("weight_max")
    private Double weightMax;
}
