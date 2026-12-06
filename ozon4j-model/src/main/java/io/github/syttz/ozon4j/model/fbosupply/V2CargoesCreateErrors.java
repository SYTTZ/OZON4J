package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2CargoesCreateErrors {

    /**
     * 错误的原因: - {@code INVALID_STATE}  供应的不可允许状态; - {@code VALIDATION_FAILED}  验证错误; - {@code WAREHOUSE_LIMITS_EXCEED}  超出仓库的限额; - {@code SUPPLY_NOT_BELONG_CONTRACTOR}  供应不属于指定的对手; - {@code SUPPLY_NOT_BELONG_COMPANY}  供应不属于指定的公司; - {@code IS_FINALIZED}  编辑供应不可; - {@code SKU_DISTRIBUTION_DISABLED}  组合分配不可; - {@code SUPPLY_IS_NOT_EMPTY}  交付包含组件分布; - {@code OPERATION_NOT_FOUND}  操作未找到; - {@code OPERATION_FAILED}  处理操作时的错误.
     */
    @JsonProperty("error_reasons")
    private List<CargoesCreateErrorsReasonEnum> errorReasons;

    /**
     * 验证错误.
     */
    @JsonProperty("items_validation")
    private List<CargoesCreateV2ErrorsItemValidation> itemsValidation;
}
