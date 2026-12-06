package io.github.syttz.ozon4j.model.pricingstrategy;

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
public class V1Competitor {

    /**
     * 允许的范围是从{@code 0.5}到{@code 1.2}.
     */
    @JsonProperty("coefficient")
    private Double coefficient;

    /**
     * 竞争对手的标识符.
     */
    @JsonProperty("competitor_id")
    private Long competitorId;
}
