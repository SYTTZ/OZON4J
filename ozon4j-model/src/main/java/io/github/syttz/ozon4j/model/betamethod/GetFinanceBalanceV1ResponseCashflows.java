package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收入和支出信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetFinanceBalanceV1ResponseCashflows {

    @JsonProperty("returns")
    private GetFinanceBalanceV1ResponseReturns returns;

    @JsonProperty("sales")
    private GetFinanceBalanceV1ResponseSales sales;

    /**
     * 其他服务的费用.
     */
    @JsonProperty("services")
    private List<GetFinanceBalanceV1ResponseService> services;
}
