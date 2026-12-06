package io.github.syttz.ozon4j.model.warehouseapi;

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
public class V1WarehouseInvalidProductsGetRequest {

    /**
     * 页面上最后值的识别符. 在第一个查询时,请空置这个字段.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 仓库标识符. 通过 [/v1/warehouse/warehouses-with-invalid-products]#operation/WarehouseWithInvalidProducts来获取参数值.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
