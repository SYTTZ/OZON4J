package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3FinanceCashFlowStatementListResponseResult {

    /**
     * 报表的列表.
     */
    @JsonProperty("cash_flows")
    private List<FinanceCashFlowStatementListResponseCashFlow> cashFlows;

    /**
     * 详细的信息.
     */
    @JsonProperty("details")
    private FinanceCashFlowStatementListResponseDetails details;

    /**
     * 报表页面数量.
     */
    @JsonProperty("page_count")
    private Long pageCount;
}
