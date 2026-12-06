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
public class WarehouseFBSReturnMileInfoResponseWarehouseReturnMileSettings {

    /**
     * 标志着要设定一个回路点.
     */
    @JsonProperty("is_return_mile_required")
    private Boolean isReturnMileRequired;

    @JsonProperty("return_point")
    private V1WarehouseFBSReturnMileInfoResponseReturnPoint returnPoint;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
