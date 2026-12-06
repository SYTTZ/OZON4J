package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 供货单时间间隔的原因.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbidden {

    /**
     * 原因是不能改变交付间隔: - {@code INVALID_ORDER_STATE}  交付申请的状态不对; - {@code IS_VIRTUAL}  虚拟交付申请; - {@code SET_TIMESLOT_DEADLINE_EXCEED}  交付申请已过期; - {@code ORDER_DOES_NOT_BELONG_TO_COMPANY}  交付申请不属于卖家.
     */
    @JsonProperty("error_reasons")
    private List<Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbiddenErrorReasonsEnum> errorReasons;
}
