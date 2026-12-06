package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格指数. [详细介绍销售商知识库的价格指数]https://seller-edu.ozon.ru/seller-rating/metrics/price-index)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoPricesResponseItemPriceIndexes {

    /**
     * 商品价格总结指数: - {@code WITHOUT_INDEX} 没有指数, - {@code SUPER} 超级有利可图, - {@code GREEN} 有利可图, - {@code YELLOW} 适度, - {@code RED} 不有利可图.
     *
     * 默认值：WITHOUT_INDEX
     */
    @JsonProperty("color_index")
    private GetProductInfoPricesResponseItemPriceIndexesColorindex colorIndex;

    @JsonProperty("competitor_index_data")
    private Productv5GetProductInfoPricesV5ResponseItemPriceIndexesIndex competitorIndexData;

    @JsonProperty("external_index_data")
    private PriceIndexesIndexExternalData externalIndexData;

    @JsonProperty("ozon_index_data")
    private PriceIndexesIndexOzonData ozonIndexData;

    @JsonProperty("self_marketplaces_index_data")
    private PriceIndexesIndexSelfData selfMarketplacesIndexData;
}
