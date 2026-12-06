package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查看货物位置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CargoInfoTrackingInfo {

    /**
     * 时间到达.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date")
    private String date;

    @JsonProperty("status")
    private CargoInfoTrackingInfoStatusEnum status;

    @JsonProperty("type")
    private CargoInfoTrackingInfoTypeEnum type;
}
