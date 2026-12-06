package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 退款和取消费费.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsReturns {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 详细说明.
     */
    @JsonProperty("items")
    private FinanceCashFlowStatementListResponseReturnService items;
}
