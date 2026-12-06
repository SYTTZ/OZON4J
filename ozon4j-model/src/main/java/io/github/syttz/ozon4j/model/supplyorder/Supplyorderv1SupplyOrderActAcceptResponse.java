package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActAcceptResponse {

    /**
     * 通过法案时的错误: - {@code UNSPECIFIED} 未确定; - {@code INVALID_STATE} 不正确的状态; - {@code SUPPLY_WITH_UTD} 从中出货.
     */
    @JsonProperty("error_reasons")
    private List<Supplyorderv1SupplyOrderActAcceptResponseErrorReasonsEnum> errorReasons;

    /**
     * 操作标识符.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
