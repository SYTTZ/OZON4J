package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间带.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoArrivalAtTimezone {

    /**
     * 钟带的名称.
     */
    @JsonProperty("iana_name")
    private String ianaName;

    /**
     * 时间带从UTC-0转移到秒钟.
     */
    @JsonProperty("offset")
    private Long offset;
}
