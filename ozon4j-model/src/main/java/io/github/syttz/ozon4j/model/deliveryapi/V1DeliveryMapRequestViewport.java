package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 获得集群和自出点的地图区域.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DeliveryMapRequestViewport {

    @JsonProperty("left_bottom")
    private DeliveryMapRequestViewportCoordinatesLeft leftBottom;

    @JsonProperty("right_top")
    private DeliveryMapRequestViewportCoordinatesRight rightTop;
}
