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
public class V1WarehouseFbsCreatePickUpTimeslotListRequest {

    @JsonProperty("address_coordinates")
    private V1WarehouseFbsCreatePickUpTimeslotListRequestAddressCoordinates addressCoordinates;

    /**
     * 这是一个大型商品的标志.
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;
}
