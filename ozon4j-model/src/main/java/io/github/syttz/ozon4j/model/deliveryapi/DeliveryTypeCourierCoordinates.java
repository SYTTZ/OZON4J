package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交付点的坐标.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryTypeCourierCoordinates {

    /**
     * 纬度.
     */
    @JsonProperty("latitude")
    private Double latitude;

    /**
     * 经度.
     */
    @JsonProperty("longitude")
    private Double longitude;
}
