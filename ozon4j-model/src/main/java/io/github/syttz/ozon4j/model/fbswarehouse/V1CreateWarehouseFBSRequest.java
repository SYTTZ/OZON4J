package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CreateWarehouseFBSRequest {

    @JsonProperty("address_coordinates")
    private CreateWarehouseFBSRequestAddressCoordinates addressCoordinates;

    @JsonProperty("courier_return_warehouse_info")
    private Warehousev1CreateWarehouseFBSRequestCourierReturnWarehouseInfo courierReturnWarehouseInfo;

    /**
     * 接收时间是几分钟. 例如,如果你传递{@code 3000},接收时间将在传递时间50小时内完成.
     */
    @JsonProperty("cut_in_time")
    private Long cutInTime;

    /**
     * 停机点的标识符.
     */
    @JsonProperty("drop_off_point_id")
    private Long dropOffPointId;

    @JsonProperty("first_mile_type")
    private CreateWarehouseFBSRequestFirstMileTypeEnum firstMileType;

    /**
     * 如果大型产品，则为 {@code true}
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("options")
    private CreateWarehouseFBSRequestOptions options;

    /**
     * 存储库电话号码,请以+7XXXXXX-XX-XX格式输入.
     */
    @JsonProperty("phone")
    private String phone;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("timeslot_id")
    private Long timeslotId;

    /**
     * 返回点标识符. 通过 [/v1/warehouse/fbs/create/return-point/list]#operation/WarehouseFBSCreateReturnPointList来获取参数值.
     */
    @JsonProperty("return_point_id")
    private Long returnPointId;

    /**
     * 工作日: - {@code MONDAY} 周一, - {@code TUESDAY} 周二, - {@code WEDNESDAY} 周三, - {@code THURSDAY} 周四, - {@code FRIDAY} 周五, - {@code SATURDAY} 周六, - {@code SUNDAY} 周日.
     */
    @JsonProperty("working_days")
    private List<CreateWarehouseFBSRequestWorkingDaysEnum> workingDays;
}
