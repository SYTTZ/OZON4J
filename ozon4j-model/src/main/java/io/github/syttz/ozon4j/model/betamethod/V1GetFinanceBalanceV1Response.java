package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 报表的平衡量.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetFinanceBalanceV1Response {

    @JsonProperty("cashflows")
    private GetFinanceBalanceV1ResponseCashflows cashflows;

    @JsonProperty("total")
    private GetFinanceBalanceV1ResponseTotal total;
}
