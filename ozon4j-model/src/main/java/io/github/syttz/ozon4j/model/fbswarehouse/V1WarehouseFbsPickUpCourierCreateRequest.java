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
public class V1WarehouseFbsPickUpCourierCreateRequest {

    /**
     * 为了获得出行计划仓库名称单,请使用 [/v1/warehouse/fbs/pickup/planning/list](#operation/WarehouseFbsPickUpPlanningList).
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
