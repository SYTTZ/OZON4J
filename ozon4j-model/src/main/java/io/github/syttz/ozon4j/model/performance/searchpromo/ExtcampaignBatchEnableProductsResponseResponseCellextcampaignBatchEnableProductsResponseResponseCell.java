package io.github.syttz.ozon4j.model.performance.searchpromo;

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
public class ExtcampaignBatchEnableProductsResponseResponseCellextcampaignBatchEnableProductsResponseResponseCell {

    /**
     * Значения ставок.
     */
    @JsonProperty("bid")
    private Double bid;

    /**
     * Ошибка, из-за которой нельзя включить продвижение товара.
     */
    @JsonProperty("error")
    private String error;

    /**
     * SKU продвигаемого товара.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * {@code true}, если продвижение товара включилось.
     */
    @JsonProperty("update")
    private Boolean update;
}
