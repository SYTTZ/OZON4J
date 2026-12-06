package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于回归货物库的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Warehousev1UpdateWarehouseFBSFirstMileRequestCourierReturnWarehouseInfo {

    /**
     * 给快递员留言.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 返回点的标识符从方法 [/v1/warehouse/fbs/create/return-point/list](#operation/WarehouseFBSCreateReturnPointList).
     */
    @JsonProperty("courier_return_warehouse_id")
    private Long courierReturnWarehouseId;

    /**
     * 要选择仓库作为返回仓库，请传 {@code true}
     */
    @JsonProperty("is_courier_return_warehouse_match")
    private Boolean isCourierReturnWarehouseMatch;
}
