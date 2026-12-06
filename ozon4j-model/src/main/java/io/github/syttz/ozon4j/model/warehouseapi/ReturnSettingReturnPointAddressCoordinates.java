package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回点的坐标.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnSettingReturnPointAddressCoordinates {

    /**
     * 纬度.
     */
    @JsonProperty("latitude")
    private String latitude;

    /**
     * 经度.
     */
    @JsonProperty("longitude")
    private String longitude;
}
