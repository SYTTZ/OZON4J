package io.github.syttz.ozon4j.model.fbosupply;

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
public class CargoesPresentRuleCargoCountPerType {

    /**
     * 货物量.
     */
    @JsonProperty("count")
    private Integer count;

    @JsonProperty("type")
    private CargoesPresentRuleCargoCountPerTypeEnum type;
}
