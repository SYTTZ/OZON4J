package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格没有佣金.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Sellerreturnsv1Moneywithoutcommission {

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 商品价格没有佣金.
     */
    @JsonProperty("price")
    private Double price;
}
