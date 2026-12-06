package io.github.syttz.ozon4j.model.reportapi;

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
public class V3FinanceCashFlowStatementListRequest {

    @JsonProperty("date")
    private Financev3Period date;

    /**
     * 查询中返回的页面号码.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 如果需要添加更多的参数来回答，则为 {@code true}
     */
    @JsonProperty("with_details")
    private Boolean withDetails;

    /**
     * 页面上的元素数量.
     */
    @JsonProperty("page_size")
    private Integer pageSize;
}
