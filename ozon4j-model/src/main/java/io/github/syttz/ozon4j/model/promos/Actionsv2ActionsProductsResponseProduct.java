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
public class Actionsv2ActionsProductsResponseProduct {

    @JsonProperty("action_price")
    private MoneyMoneyActionpricetoautoadd actionPrice;

    @JsonProperty("action_price_before_auto_add")
    private MoneyMoneyActionpricebeforeautoadd actionPriceBeforeAutoAdd;

    @JsonProperty("add_mode")
    private Actionsv2ActionsProductsResponseProductAddModeEnum addMode;

    @JsonProperty("alert_max_action_price")
    private MoneyMoneyAlertmaxactionprice alertMaxActionPrice;

    /**
     * 如果商品价格高于推价格.，则为 {@code true}
     */
    @JsonProperty("alert_max_action_price_failed")
    private Boolean alertMaxActionPriceFailed;

    /**
     * 商品增值量.
     */
    @JsonProperty("current_boost")
    private Double currentBoost;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果货物处于隔离状态，则为 {@code true}
     */
    @JsonProperty("is_quarantined")
    private Boolean isQuarantined;

    @JsonProperty("marketplace_seller_price")
    private MoneyMoneyFBPget marketplaceSellerPrice;

    @JsonProperty("max_action_price")
    private MoneyMoneyMaxactionprice maxActionPrice;

    /**
     * 增长最大的比例是百分比.
     */
    @JsonProperty("max_boost")
    private Double maxBoost;

    /**
     * 增长率的最低值是百分比.
     */
    @JsonProperty("min_boost")
    private Double minBoost;

    @JsonProperty("min_seller_price")
    private MoneyMoneyMinsellerprice minSellerPrice;

    /**
     * 股票类型的商品单位最小数量 流量折扣
     */
    @JsonProperty("min_stock")
    private Long minStock;

    @JsonProperty("price")
    private MoneyMoneyPrice price;

    @JsonProperty("price_max_elastic")
    private MoneyMoneyPricemaxelastic priceMaxElastic;

    @JsonProperty("price_min_elastic")
    private MoneyMoneyPriceminelastic priceMinElastic;

    /**
     * 建议参加活动的商品数量.
     */
    @JsonProperty("recommended_stock")
    private Long recommendedStock;

    /**
     * 股票类型的商品单位数 流量折扣
     */
    @JsonProperty("stock")
    private Long stock;

    @JsonProperty("website_prices")
    private Actionsv2ActionsProductsResponseProductProductWebsitePrices websitePrices;
}
