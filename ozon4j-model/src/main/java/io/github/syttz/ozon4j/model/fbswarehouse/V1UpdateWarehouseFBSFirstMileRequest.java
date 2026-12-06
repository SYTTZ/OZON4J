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
public class V1UpdateWarehouseFBSFirstMileRequest {

    @JsonProperty("courier_return_warehouse_info")
    private Warehousev1UpdateWarehouseFBSFirstMileRequestCourierReturnWarehouseInfo courierReturnWarehouseInfo;

    /**
     * 接收时间是几分钟. 例如,如果你传递{@code 3000},接收时间将在传递时间50小时内完成.
     */
    @JsonProperty("cut_in_time")
    private Long cutInTime;

    /**
     * 如果是{@code first_mile_type = DROP_OFF},则必须设置.
     */
    @JsonProperty("drop_off_point_id")
    private Long dropOffPointId;

    @JsonProperty("first_mile_type")
    private V1UpdateWarehouseFBSFirstMileRequestFirstMileTypeEnum firstMileType;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("timeslot_id")
    private Long timeslotId;

    /**
     * 返回点标识符. 通过 [/v1/warehouse/fbs/update/return-point/list]#operation/WarehouseFBSUpdateReturnPointList获取参数值.
     */
    @JsonProperty("return_point_id")
    private Long returnPointId;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
