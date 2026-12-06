package io.github.syttz.ozon4j.model.orderdirect;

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
public class V1FbpOrderDirectSellerDlvEditRequest {

    /**
     * 车手的身份.
     */
    @JsonProperty("driver_name")
    private String driverName;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("supply_id")
    private String supplyId;

    /**
     * 这是车号.
     */
    @JsonProperty("vehicle_number")
    private String vehicleNumber;

    /**
     * 这是一辆车型.
     */
    @JsonProperty("vehicle_type")
    private String vehicleType;
}
