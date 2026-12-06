package io.github.syttz.ozon4j.model.pricesstocks;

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
public class ProductGetProductInfoPricesV5ResponseItem {

    /**
     * 销商知识库中查看更多销商知识库
     */
    @JsonProperty("acquiring")
    private Double acquiring;

    @JsonProperty("commissions")
    private ItemCommissionsv5 commissions;

    /**
     * 卖家的营销股份.
     */
    @JsonProperty("marketing_actions")
    private ItemMarketing marketingActions;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("price")
    private ItemPricev5 price;

    @JsonProperty("price_indexes")
    private GetProductInfoPricesResponseItemPriceIndexes priceIndexes;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 商品的量重.
     */
    @JsonProperty("volume_weight")
    private Double volumeWeight;
}
