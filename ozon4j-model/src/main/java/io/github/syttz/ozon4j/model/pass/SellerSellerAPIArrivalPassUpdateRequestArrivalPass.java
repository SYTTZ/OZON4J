package io.github.syttz.ozon4j.model.pass;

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
public class SellerSellerAPIArrivalPassUpdateRequestArrivalPass {

    /**
     * 车手的身份.
     */
    @JsonProperty("driver_name")
    private String driverName;

    /**
     * 司机的电话号码.
     */
    @JsonProperty("driver_phone")
    private String driverPhone;

    /**
     * 通过标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 这是车号.
     */
    @JsonProperty("vehicle_license_plate")
    private String vehicleLicensePlate;

    /**
     * 这是一辆车.
     */
    @JsonProperty("vehicle_model")
    private String vehicleModel;

    /**
     * 如果您将将返回的产品输出.，则为 {@code true}
     */
    @JsonProperty("with_returns")
    private Boolean withReturns;
}
