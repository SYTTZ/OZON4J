package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 车辆和司机的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1VehicleInfo {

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
     * 这是一辆车.
     */
    @JsonProperty("vehicle_model")
    private String vehicleModel;

    /**
     * 这是车号.
     */
    @JsonProperty("vehicle_number")
    private String vehicleNumber;
}
