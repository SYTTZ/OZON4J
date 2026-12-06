package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 车辆和司机信息,只用于接货.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderDetailsResponseVehicleValue {

    /**
     * 如果车手的信息已删除，则为 {@code true}
     */
    @JsonProperty("driver_is_deleted")
    private Boolean driverIsDeleted;

    /**
     * 司机的姓名.
     */
    @JsonProperty("driver_name")
    private String driverName;

    /**
     * 司机的电话.
     */
    @JsonProperty("driver_phone")
    private String driverPhone;

    /**
     * 如果车辆信息已删除，则为 {@code true}
     */
    @JsonProperty("vehicle_is_deleted")
    private Boolean vehicleIsDeleted;

    /**
     * 这是一台车型.
     */
    @JsonProperty("vehicle_model")
    private String vehicleModel;

    /**
     * 这是车号.
     */
    @JsonProperty("vehicle_number")
    private String vehicleNumber;
}
