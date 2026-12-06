package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayResponseAccrualPostingProductDelivery {

    /**
     * 交货服务费用.
     */
    @JsonProperty("services")
    private List<Financev1GetFinanceAccrualByDayResponseAccrualPostingProductDeliveryService> services;

    @JsonProperty("total_accrued")
    private MoneyMoneyTotalAccrued totalAccrued;
}
