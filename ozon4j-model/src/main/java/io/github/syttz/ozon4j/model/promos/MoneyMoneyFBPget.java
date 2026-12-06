package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格包括股票,除了股票,在Ozon的账户上.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MoneyMoneyFBPget {

    /**
     * 金额.
     */
    @JsonProperty("amount")
    private String amount;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;
}
