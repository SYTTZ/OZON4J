package io.github.syttz.ozon4j.model.fbotransport;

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
public class Cargoesv1CargoesTransportActivateStatusResponse {

    /**
     * 运输货物位置的启动或关闭错误: - {@code OPERATION_NOT_FOUND} 操作未找到; - {@code SUPPLY_IS_FINALIZED}, {@code CAN_NOT_EDIT_TAG} 不能改变交付; - {@code UNDEFINED} 未知错误.
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv1CargoesTransportActivateStatusResponseErrorReasonsEnum> errorReasons;

    @JsonProperty("status")
    private Cargoesv1CargoesTransportActivateStatusResponseStatusEnum status;
}
