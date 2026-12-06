package io.github.syttz.ozon4j.model.promosbeta;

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
public class Actionsv1ActionsAutoAddProductsListResponseProducts {

    /**
     * 股价.
     */
    @JsonProperty("action_price_to_auto_add")
    private Double actionPriceToAutoAdd;

    /**
     * 加入商品类型: - 自動增添{@code AUTO}; - 自動增添{@code MANUAL}  自動增添.
     */
    @JsonProperty("add_mode")
    private String addMode;

    /**
     * 价格货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 商品价格包括股票,除了股票,在Ozon的账户上.
     */
    @JsonProperty("marketplace_seller_price")
    private Double marketplaceSellerPrice;

    /**
     * 股票增值的商品价格.
     */
    @JsonProperty("max_discount_price")
    private Double maxDiscountPrice;

    /**
     * 股票类型的商品单位最小数量 流量折扣
     */
    @JsonProperty("min_action_quantity")
    private Long minActionQuantity;

    /**
     * 股票使用后的商品价格.
     */
    @JsonProperty("min_seller_price")
    private Double minSellerPrice;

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
     * 商品价格没有折扣.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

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
}
