package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 支付与业务合作伙伴忠诚度的机制.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetFinanceBalanceV1ResponsePartnerMoney {

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 金额.
     */
    @JsonProperty("value")
    private Double value;
}
