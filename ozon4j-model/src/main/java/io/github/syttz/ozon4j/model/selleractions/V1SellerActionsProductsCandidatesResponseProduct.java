package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SellerActionsProductsCandidatesResponseProduct {

    /**
     * 商品价格,包括股票.
     */
    @JsonProperty("action_price")
    private Double actionPrice;

    /**
     * 如果不参与股票,该商品的基本价格是Ozon上售出的.
     */
    @JsonProperty("base_price")
    private Double basePrice;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 百分比的折扣.
     */
    @JsonProperty("discount_percent")
    private Double discountPercent;

    /**
     * 如果商品参与了股票，则为 {@code true}
     */
    @JsonProperty("is_active")
    private Boolean isActive;

    /**
     * 对于自动增加商品到股票的最低价格.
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
     * 商品价格对买家来说是什么?
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 量子尺寸.
     */
    @JsonProperty("quant_size")
    private Long quantSize;

    @JsonProperty("quant_type")
    private V1SellerActionsProductsCandidatesResponseProductQuantTypeEnum quantType;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private List<Long> sku;
}
