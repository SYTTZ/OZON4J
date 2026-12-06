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
public class V1GetCompetitorsResponse {

    /**
     * 竞争对手的名单.
     */
    @JsonProperty("competitor")
    private List<GetCompetitorsResponseCompetitorInfo> competitor;

    /**
     * 竞争对手的总数.
     */
    @JsonProperty("total")
    private Integer total;
}
