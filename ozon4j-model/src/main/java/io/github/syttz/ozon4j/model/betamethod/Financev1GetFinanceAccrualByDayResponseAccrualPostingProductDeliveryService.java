package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayResponseAccrualPostingProductDeliveryService {

    @JsonProperty("accrued")
    private MoneyMoneyAccrued accrued;

    /**
     * 计算类型标识符. 通过 [/v1/finance/accrual/types]#operation/GetFinanceAccrualTypes来获取参数值.
     */
    @JsonProperty("type_id")
    private Integer typeId;
}
