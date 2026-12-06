package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 废弃物成本.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Sellerreturnsv1Moneyutilization {

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 废弃物成本.
     */
    @JsonProperty("price")
    private Double price;
}
