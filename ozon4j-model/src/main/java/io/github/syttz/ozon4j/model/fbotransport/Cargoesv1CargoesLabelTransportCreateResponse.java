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
public class Cargoesv1CargoesLabelTransportCreateResponse {

    /**
     * 输送货物位置标签生成错误: - {@code INVALID_STATE}  无法供应的情况; - {@code OPERATION_NOT_FOUND}  运行未找到; - {@code OPERATION_FAILED}  运行未找到; - {@code SUPPLY_NOT_BELONG_CONTRACTOR}  运输不属于法人; - {@code SUPPLY_NOT_BELONG_COMPANY}  供应申请不属于卖家; - {@code SUPPLY_IS_EMPTY}  没有货物位置; - {@code CARGOES_NOT_FOUND}  货物位置未找到.
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv1CargoesLabelTransportCreateResponseErrorReasonsEnum> errorReasons;

    /**
     * 运营标识符. 通过 [/v1/cargoes/label/transport-by-order/status]
     */
    @JsonProperty("operation_id")
    private String operationId;
}
