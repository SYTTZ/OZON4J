package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1SupplyOrderCancelStatusResponse {

    /**
     * 由于未能取消供应申请的原因: - {@code INVALID_ORDER_STATE}  供应申请的状态错误. - {@code ORDER_IS_VIRTUAL}  虚拟申请. - {@code ORDER_DOES_NOT_BELONG_TO_CONTRACTOR}  供应申请不属于您的法律人. - {@code ORDER_DOES_NOT_BELONG_TO_COMPANY}  供应申请不属于卖家. - {@code OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS}  取消过程中的供应申请.
     */
    @JsonProperty("error_reasons")
    private List<SupplyOrderCancelStatusResponseCancelOrderError> errorReasons;

    @JsonProperty("result")
    private SupplyOrderCancelStatusResponseResult result;

    @JsonProperty("status")
    private V1SupplyOrderCancelStatusResponseStatus status;
}
