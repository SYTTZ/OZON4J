package io.github.syttz.ozon4j.model.analyticsapi;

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
public class AnalyticsStockOnWarehouseRequest {

    /**
     * 页面上的答案数量.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("warehouse_type")
    private AnalyticsGetStockOnWarehousesRequestWarehouseType warehouseType;
}
