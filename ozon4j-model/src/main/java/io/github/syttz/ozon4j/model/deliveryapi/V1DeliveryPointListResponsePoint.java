package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于自带离境的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DeliveryPointListResponsePoint {

    @JsonProperty("coordinate")
    private DeliveryPointListResponsePointCoordinates coordinate;

    /**
     * 卡上的点标识符.
     */
    @JsonProperty("map_point_id")
    private Long mapPointId;
}
