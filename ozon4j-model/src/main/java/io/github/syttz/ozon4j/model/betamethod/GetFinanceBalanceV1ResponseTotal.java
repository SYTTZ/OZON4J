package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 总体的平衡数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetFinanceBalanceV1ResponseTotal {

    @JsonProperty("accrued")
    private V1GetFinanceBalanceV1ResponseAccruedMoney accrued;

    @JsonProperty("closing_balance")
    private V1GetFinanceBalanceV1ResponseClosingBalanceMoney closingBalance;

    @JsonProperty("opening_balance")
    private V1GetFinanceBalanceV1ResponseOpeningBalanceMoney openingBalance;

    /**
     * 期付款.
     */
    @JsonProperty("payments")
    private List<V1GetFinanceBalanceV1ResponsePaymentsMoney> payments;
}
