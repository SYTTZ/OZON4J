package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1CargoesRulesGetResponse {

    /**
     * 清单,包括填充货物的规则.
     */
    @JsonProperty("supply_check_lists")
    private List<CargoesRulesGetResponseSupplyCheck> supplyCheckLists;
}
