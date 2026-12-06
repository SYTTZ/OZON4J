package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格指数.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponsePriceIndexes {

    @JsonProperty("color_index")
    private PriceIndexesColorIndex colorIndex;

    @JsonProperty("external_index_data")
    private PriceIndexesIndexDataExternal externalIndexData;

    @JsonProperty("ozon_index_data")
    private PriceIndexesIndexDataOzon ozonIndexData;

    @JsonProperty("self_marketplaces_index_data")
    private PriceIndexesIndexDataSelf selfMarketplacesIndexData;
}
