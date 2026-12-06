package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图的可见性区域右上角的坐标.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryMapResponseClusterCoordinatesRight {

    /**
     * 纬度.
     */
    @JsonProperty("lat")
    private Double lat;

    /**
     * 经度.
     */
    @JsonProperty("long")
    private Double long_;
}
