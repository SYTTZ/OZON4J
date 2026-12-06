package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于委员会的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Sellerreturnsv1Moneycommission {

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 委员会规模.
     */
    @JsonProperty("price")
    private Double price;
}
