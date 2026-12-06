package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的价值.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsSummaryApprovedAmount {

    @JsonProperty("amount")
    private MoneyMoneySupplyActAmount amount;

    @JsonProperty("amount_vat")
    private MoneyMoneySupplyActAmountVat amountVat;

    @JsonProperty("amount_without_vat")
    private MoneyMoneySupplyActAmountWithoutVat amountWithoutVat;
}
