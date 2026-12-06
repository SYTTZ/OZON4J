package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActSummaryGetResponse {

    /**
     * 剧情列表.
     */
    @JsonProperty("supplies_acts")
    private List<Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActs> suppliesActs;
}
