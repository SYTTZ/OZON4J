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
public class V1UpdateSupplyOrderTimeslotResponse {

    /**
     * 可能的错误: - {@code UNSPECIFIED} 状态未显示; - {@code INVALID_ORDER_STATE} 订单状态错误; - {@code INCOMPATIBLE_ORDER_FLOW} 交付间隔状态错误; - {@code SET_TIMESLOT_DEADLINE_EXCEED} 交付时间过期; - {@code OUT_OF_ALLOWED_RANGE} 您输入了交付间隔的错误值; - {@code ORDER_NOT_BELONG_CONTRACTOR} 申请是由其他法律人创建的,无法处理; - {@code ORDER_NOT_BELONG_COMPANY} 申请不属于您的办公室,无法处理; - {@code UPDATE_TIMESLOT_ERROR_PICKUP_ORDER_LIMIT_EXCEEDED} 超过邮寄申请的每天限制; - {@code UPDATE_TIMESLOT_ERROR_LIMIT_OF_CHANGING_TIMESLOT_EXCEEDED} 超过交货间隔变化限制.
     */
    @JsonProperty("errors")
    private List<V1UpdateTimeslotError> errors;

    /**
     * 操作标识符.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
