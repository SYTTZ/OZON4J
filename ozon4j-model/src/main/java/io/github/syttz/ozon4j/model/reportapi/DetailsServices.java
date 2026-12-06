package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 处理和运输费用.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsServices {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 详细说明.
     */
    @JsonProperty("items")
    private FinanceCashFlowStatementListResponseDeliveryService items;
}
