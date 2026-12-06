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
public class ListDropOffPointsForCreateFBSWarehouseResponseDropOffPoint {

    /**
     * 停机场的地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("coordinates")
    private V1ListDropOffPointsForCreateFBSWarehouseResponseCoordinates coordinates;

    /**
     * 送货的折扣率.
     */
    @JsonProperty("discount_percent")
    private Double discountPercent;

    /**
     * 停机点的标识符.
     */
    @JsonProperty("id")
    private String id;

    @JsonProperty("last_transit_time_local")
    private TypeTimeOfDay lastTransitTimeLocal;

    @JsonProperty("type")
    private V1ListDropOffPointsForCreateFBSWarehouseResponseDropOffPointTypeEnum type;
}
