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
public class SellerapiProduct {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("id")
    private Double id;

    /**
     * 现在的价格是没有折扣的.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 股价.
     */
    @JsonProperty("action_price")
    private Double actionPrice;

    /**
     * 如果商品价格高于推价格.，则为 {@code true}
     */
    @JsonProperty("alert_max_action_price_failed")
    private Boolean alertMaxActionPriceFailed;

    /**
     * 股价推的商品.
     */
    @JsonProperty("alert_max_action_price")
    private Double alertMaxActionPrice;

    /**
     * 股价最高价格.
     */
    @JsonProperty("max_action_price")
    private Double maxActionPrice;

    /**
     * 增加商品的类型:自动或由卖家手动.
     */
    @JsonProperty("add_mode")
    private String addMode;

    /**
     * 股票类型的商品单位最小数量 流量折扣
     */
    @JsonProperty("min_stock")
    private Double minStock;

    /**
     * 股票类型的商品单位数 流量折扣
     */
    @JsonProperty("stock")
    private Double stock;

    /**
     * 商品增值量.
     */
    @JsonProperty("current_boost")
    private Double currentBoost;

    /**
     * 商品价格为最低的增值.
     */
    @JsonProperty("price_min_elastic")
    private Double priceMinElastic;

    /**
     * 商品价格是最大的增值.
     */
    @JsonProperty("price_max_elastic")
    private Double priceMaxElastic;

    /**
     * 增长率的最低值是百分比.
     */
    @JsonProperty("min_boost")
    private Double minBoost;

    /**
     * 增长最大的比例是百分比.
     */
    @JsonProperty("max_boost")
    private Double maxBoost;
}
