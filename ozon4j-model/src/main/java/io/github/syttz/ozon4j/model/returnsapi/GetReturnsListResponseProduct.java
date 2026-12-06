package io.github.syttz.ozon4j.model.returnsapi;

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
public class GetReturnsListResponseProduct {

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("price")
    private Sellerreturnsv1Moneyproduct price;

    @JsonProperty("price_without_commission")
    private Sellerreturnsv1Moneywithoutcommission priceWithoutCommission;

    /**
     * 百分比的佣金.
     */
    @JsonProperty("commission_percent")
    private Double commissionPercent;

    @JsonProperty("commission")
    private Sellerreturnsv1Moneycommission commission;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;
}
