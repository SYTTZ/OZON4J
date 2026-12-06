package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收回费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetFinanceBalanceV1ResponseReturns {

    @JsonProperty("amount")
    private V1GetFinanceBalanceV1ResponseReturnsMoney amount;

    @JsonProperty("amount_details")
    private GetFinanceBalanceV1ResponseReturnsDetails amountDetails;

    @JsonProperty("fee")
    private V1GetFinanceBalanceV1ResponseFeeMoney fee;
}
