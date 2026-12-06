package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetStrategyListResponse {

    /**
     * 战略的列表.
     */
    @JsonProperty("strategies")
    private List<GetStrategyListResponseStrategy> strategies;

    /**
     * 总计的战略.
     */
    @JsonProperty("total")
    private Integer total;
}
