package io.github.syttz.ozon4j.model.fbo;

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
public class V1SupplyOrderPassStatusResponse {

    /**
     * 错误的原因: - {@code UNSPECIFIED} 状态未显示; - {@code INVALID_ORDER_STATE} 申请状态不确实; - {@code VEHICLE_NOT_REQUIRED} 不必显示汽车数据; - {@code ORDER_NOT_BELONG_CONTRACTOR} 申请是由其他法律人创建的,无法处理; - {@code ORDER_NOT_BELONG_COMPANY} 申请不属于您的办公室,无法处理.
     */
    @JsonProperty("errors")
    private List<V1SetVehicleError> errors;

    @JsonProperty("result")
    private V1SupplyOrderPassStatusResponseStatus result;
}
