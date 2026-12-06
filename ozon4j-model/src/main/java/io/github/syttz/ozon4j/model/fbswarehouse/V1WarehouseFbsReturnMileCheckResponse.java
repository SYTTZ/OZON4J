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
public class V1WarehouseFbsReturnMileCheckResponse {

    /**
     * 如果需要设定返回英里,以运送送货物.，则为 {@code true}
     */
    @JsonProperty("is_courier_return_mile_available")
    private Boolean isCourierReturnMileAvailable;

    /**
     * 如果需要设定退货英里,以便从出货地点出货.，则为 {@code true}
     */
    @JsonProperty("is_dropoff_return_mile_available")
    private Boolean isDropoffReturnMileAvailable;

    /**
     * 标志着要设定一个回路.
     */
    @JsonProperty("should_set_return_mile")
    private Boolean shouldSetReturnMile;

    /**
     * 没有什么理由可以设定返点英里.
     */
    @JsonProperty("unavailability_reasons")
    private List<String> unavailabilityReasons;
}
