package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于回归点的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnSettingReturnPoint {

    /**
     * 返回点的地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("address_coordinates")
    private ReturnSettingReturnPointAddressCoordinates addressCoordinates;

    /**
     * 返回点的标识符.
     */
    @JsonProperty("id")
    private Long id;

    @JsonProperty("type")
    private ReturnSettingReturnPointTypeEnum type;

    /**
     * 返回站的工作日.
     */
    @JsonProperty("working_days")
    private List<ReturnSettingReturnPointWorkingDays> workingDays;
}
