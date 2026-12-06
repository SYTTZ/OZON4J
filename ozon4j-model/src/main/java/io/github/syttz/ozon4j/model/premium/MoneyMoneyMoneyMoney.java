package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 没有股票的商品价格,我们不会提高买家价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MoneyMoneyMoneyMoney {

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
