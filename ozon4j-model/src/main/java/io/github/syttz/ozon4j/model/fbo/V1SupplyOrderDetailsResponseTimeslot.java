package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间段的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SupplyOrderDetailsResponseTimeslot {

    /**
     * 原因是不能选择交付间隔: - {@code UNSPECIFIED} 未确定; - {@code INVALID_ORDER_STATE} 无法在现状的申请中设置时段; - {@code ORDER_IS_VIRTUAL} 虚拟的交付申请; - {@code SET_TIMESLOT_DEADLINE_EXCEED} 时间时间的时间已经过去了; - {@code ORDER_DOES_NOT_BELONG_TO_COMPANY} 交付申请不属于卖家; - {@code UNDEFINED} 未知.
     */
    @JsonProperty("can_not_set_reasons")
    private List<TimeslotCanNotSetTimeslotReasonEnum> canNotSetReasons;

    /**
     * 如果可以改变交货间隔，则为 {@code true}
     */
    @JsonProperty("can_set")
    private Boolean canSet;

    @JsonProperty("value")
    private SupplyOrderDetailsResponseTimeslotValue value;
}
