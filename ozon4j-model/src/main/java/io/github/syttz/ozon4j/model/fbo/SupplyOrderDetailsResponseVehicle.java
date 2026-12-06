package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 车辆和车辆的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderDetailsResponseVehicle {

    /**
     * 原因是不能指或改变车辆或车辆的信息: - {@code UNSPECIFIED} 未确定; - {@code INVALID_ORDER_STATE} 不能在当前的申请状态中设置车辆信息; - {@code VEHICLE_NOT_REQUIRED} 不必指车辆; - {@code ORDER_DOES_NOT_BELONG_TO_COMPANY} 供应申请不属于卖家; - {@code UNDEFINED} 未知.
     */
    @JsonProperty("can_not_set_reasons")
    private List<VehicleCanNotSetVehicleReasonEnum> canNotSetReasons;

    /**
     * 如果您可以更改驾驶员或车辆信息，则为 {@code true}
     */
    @JsonProperty("can_set")
    private Boolean canSet;

    @JsonProperty("value")
    private SupplyOrderDetailsResponseVehicleValue value;
}
