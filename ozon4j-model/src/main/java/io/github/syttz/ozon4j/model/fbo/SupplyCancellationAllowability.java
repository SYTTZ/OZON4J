package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 否则可能会被取消.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCancellationAllowability {

    /**
     * 原因是不能取消的: - {@code UNSPECIFIED} 未确定; - {@code INVALID_SUPPLY_STATE} 不正确的供应状态; - {@code SUPPLY_IS_VIRTUAL} 虚拟的供应; - {@code SUPPLY_HAS_ACTIVE_UTD} 供应有活跃的违规行为; - {@code SUPPLY_DOES_NOT_BELONG_TO_COMPANY} 供应不属于卖家; - {@code PICKUP_SUPPLY_IS_LOCKED_DOWN} 被封锁的供应编辑; - {@code UNDEFINED} 未知.
     */
    @JsonProperty("can_not_set_reasons")
    private List<CancellationAllowabilityCanNotCancelSupplyReasonEnum> canNotSetReasons;

    /**
     * 如果可取消出货，则为 {@code true}
     */
    @JsonProperty("can_set")
    private Boolean canSet;
}
