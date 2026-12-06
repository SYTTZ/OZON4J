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
public class V1ListDropOffPointsForUpdateFBSWarehouseRequest {

    @JsonProperty("search")
    private ListDropOffPointsForUpdateFBSWarehouseRequestSearch search;

    /**
     * 通过现有FBS库进行过.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
