package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 补偿和其他费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsOthers {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 详细说明.
     */
    @JsonProperty("items")
    private List<FinanceCashFlowStatementListResponseDetailsOthers> items;
}
