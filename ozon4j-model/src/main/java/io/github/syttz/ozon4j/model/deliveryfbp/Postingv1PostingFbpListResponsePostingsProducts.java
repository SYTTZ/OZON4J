package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class Postingv1PostingFbpListResponsePostingsProducts {

    @JsonProperty("customer_price")
    private io.github.syttz.ozon4j.model.betamethod.MoneyMoneyCustomerPrice customerPrice;

    /**
     * 商品名称在订单中.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("price")
    private io.github.syttz.ozon4j.model.fbo.MoneypostingMoney price;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("seller_price")
    private io.github.syttz.ozon4j.model.betamethod.MoneyMoneySellerprice2 sellerPrice;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
