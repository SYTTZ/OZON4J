package io.github.syttz.ozon4j.model.returnsapi;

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
public class V1ReturnsSettingsUtilizationUpdateRequest {

    @JsonProperty("utilization_price")
    private ReturnsSettingsUtilizationUpdateRequestUtilizationPrice utilizationPrice;

    @JsonProperty("utilization_price_defects")
    private ReturnsSettingsUtilizationUpdateRequestUtilizationPriceDefects utilizationPriceDefects;
}
