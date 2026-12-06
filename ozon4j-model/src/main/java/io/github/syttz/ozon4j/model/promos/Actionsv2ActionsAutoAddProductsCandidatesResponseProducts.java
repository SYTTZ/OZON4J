package io.github.syttz.ozon4j.model.promos;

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
public class Actionsv2ActionsAutoAddProductsCandidatesResponseProducts {

    @JsonProperty("action_price_to_auto_add")
    private MoneyMoneyActionpricetoautoadd actionPriceToAutoAdd;

    @JsonProperty("base_price")
    private MoneyMoneyBaseprice basePrice;

    /**
     * 价格货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 如果股票限制的有效期已过期，则为 {@code true}
     */
    @JsonProperty("has_expired_min_seller_price")
    private Boolean hasExpiredMinSellerPrice;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果商品是手工添加的，则为 {@code true}
     */
    @JsonProperty("is_manually_added")
    private Boolean isManuallyAdded;

    @JsonProperty("marketplace_seller_price")
    private MoneyMoneyFBPget marketplaceSellerPrice;

    @JsonProperty("max_discount_price")
    private MoneyMoneyMaxdiscountprice maxDiscountPrice;

    /**
     * 股票类型的商品单位最小数量 流量折扣
     */
    @JsonProperty("min_action_quantity")
    private Long minActionQuantity;

    @JsonProperty("min_seller_price")
    private MoneyMoneyMinsellerprice minSellerPrice;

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

    @JsonProperty("price")
    private MoneyMoneyPrice price;

    /**
     * 股票中的商品数量.
     */
    @JsonProperty("quantity_to_auto_add")
    private Long quantityToAutoAdd;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    @JsonProperty("website_prices")
    private Actionsv2ActionsAutoAddProductsCandidatesResponseProductWebsitePrices websitePrices;

    /**
     * 如果货物在汽车补充后进入隔离，则为 {@code true}
     */
    @JsonProperty("will_be_quarantined")
    private Boolean willBeQuarantined;
}
