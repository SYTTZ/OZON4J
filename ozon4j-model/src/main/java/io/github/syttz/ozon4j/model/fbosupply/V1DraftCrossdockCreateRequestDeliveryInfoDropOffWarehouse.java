package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 如果是{@code type = DROPOFF},则必须设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouse {

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    @JsonProperty("warehouse_type")
    private V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum warehouseType;
}
