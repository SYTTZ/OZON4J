package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间的费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsPayment {

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 支付金额.
     */
    @JsonProperty("payment")
    private Double payment;
}
