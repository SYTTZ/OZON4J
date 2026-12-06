package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 卖家的运输细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DirectDetailsBySellerDetails {

    /**
     * 车手的身份.
     */
    @JsonProperty("driver_name")
    private String driverName;

    /**
     * 交通交通登记号码.
     */
    @JsonProperty("vehicle_registration_number")
    private String vehicleRegistrationNumber;

    /**
     * 交通工具的类型.
     */
    @JsonProperty("vehicle_type")
    private String vehicleType;
}
