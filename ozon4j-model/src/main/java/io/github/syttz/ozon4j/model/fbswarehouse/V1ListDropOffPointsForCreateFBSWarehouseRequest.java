package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1ListDropOffPointsForCreateFBSWarehouseRequest {

    @JsonProperty("coordinates")
    private V1ListDropOffPointsForCreateFBSWarehouseRequestCoordinates coordinates;

    /**
     * 国家的代码是ISO 2格式的.
     */
    @JsonProperty("country_code")
    private String countryCode;

    /**
     * 如果大型产品，则为 {@code true}
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    @JsonProperty("search")
    private ListDropOffPointsForCreateFBSWarehouseRequestSearch search;
}
