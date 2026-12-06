package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 集群中点的地图区域.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryMapResponseClusterViewport {

    @JsonProperty("left_bottom")
    private DeliveryMapResponseClusterCoordinatesLeft leftBottom;

    @JsonProperty("right_top")
    private DeliveryMapResponseClusterCoordinatesRight rightTop;
}
