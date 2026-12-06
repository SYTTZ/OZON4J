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
public class V1SupplyOrderContentUpdateValidationRequest {

    /**
     * 供应新商品组合的标识符.
     */
    @JsonProperty("new_bundle_id")
    private String newBundleId;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
