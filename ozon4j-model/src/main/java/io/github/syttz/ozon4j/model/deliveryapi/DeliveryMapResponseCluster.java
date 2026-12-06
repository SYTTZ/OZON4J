package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryMapResponseCluster {

    @JsonProperty("coordinate")
    private DeliveryMapResponseClusterCoordinates coordinate;

    /**
     * 如果所有点都在一个建筑物里.，则为 {@code true}
     */
    @JsonProperty("is_same_building")
    private Boolean isSameBuilding;

    /**
     * 它们是地图上的点标识符.
     */
    @JsonProperty("map_point_ids")
    private List<Long> mapPointIds;

    /**
     * 集群中的点数.
     */
    @JsonProperty("points_count")
    private Integer pointsCount;

    @JsonProperty("viewport")
    private DeliveryMapResponseClusterViewport viewport;
}
