package io.github.syttz.ozon4j.model.premium;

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
public class Productv1ProductPricesDetailsResponsePricePriceIndex {

    @JsonProperty("external_index_data")
    private Productv1ProductPricesDetailsResponsePricePriceIndexIndexData externalIndexData;

    @JsonProperty("self_index_data")
    private Productv1ProductPricesDetailsResponsePricePriceIndexIndexDataSelf selfIndexData;
}
