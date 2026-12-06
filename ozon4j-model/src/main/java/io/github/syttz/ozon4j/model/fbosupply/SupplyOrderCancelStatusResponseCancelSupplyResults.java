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
public class SupplyOrderCancelStatusResponseCancelSupplyResults {

    /**
     * 原因是无法取消的: - {@code INVALID_SUPPLY_STATE} 不合适的供应状态. - {@code SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR} 供应不属于法人. - {@code SUPPLY_DOES_NOT_BELONG_TO_COMPANY} 供应不属于卖家. - {@code SUPPLY_DOES_NOT_BELONG_TO_ORDER} 供应不属于供应申请. - {@code SUPPLY_BELONGS_TO_VIRTUAL_ORDER} 供应属于虚拟的供应申请. - {@code OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS} 在取消过程中供应.
     */
    @JsonProperty("error_reasons")
    private List<CancelSupplyResultsCancelSupplyError> errorReasons;

    /**
     * 如果交付取消，则为 {@code true}
     */
    @JsonProperty("is_supply_cancelled")
    private Boolean isSupplyCancelled;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
