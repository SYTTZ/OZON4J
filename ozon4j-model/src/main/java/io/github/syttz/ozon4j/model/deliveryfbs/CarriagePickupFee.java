package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收费的货物.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CarriagePickupFee {

    /**
     * 货币代码.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 运送给Ozon的预先费用.
     */
    @JsonProperty("value")
    private Double value;
}
