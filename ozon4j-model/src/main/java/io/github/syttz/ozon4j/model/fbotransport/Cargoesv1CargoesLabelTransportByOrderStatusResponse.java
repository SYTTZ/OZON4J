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
public class Cargoesv1CargoesLabelTransportByOrderStatusResponse {

    /**
     * 运输货物位置标签生成错误: - {@code ORDER_NOT_FOUND} 申请未找到; - {@code OPERATION_NOT_FOUND} 操作未找到; - {@code OPERATION_FAILED} 操作已错误完成; - {@code ALL_SUPPLIES_SKIPPED} 没有供应标签; - {@code LABELS_COUNT_EXCEED} 生成的标签数量超过; - {@code UNDEFINED} 未知错误.
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv1CargoesLabelTransportByOrderStatusResponseErrorReasonsEnum> errorReasons;

    @JsonProperty("result")
    private Cargoesv1CargoesLabelTransportByOrderStatusResponseResult result;

    @JsonProperty("status")
    private Cargoesv1CargoesLabelTransportByOrderStatusResponseStatusEnum status;
}
