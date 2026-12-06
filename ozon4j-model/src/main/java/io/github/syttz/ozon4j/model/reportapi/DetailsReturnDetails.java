package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 退出和取消.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsReturnDetails {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 收回的金额,包括佣金.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 退款和取消费费.
     */
    @JsonProperty("return_services")
    private DetailsReturns returnServices;
}
