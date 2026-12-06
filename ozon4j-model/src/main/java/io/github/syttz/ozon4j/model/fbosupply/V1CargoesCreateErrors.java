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
public class V1CargoesCreateErrors {

    /**
     * 错误的原因: - {@code INVALID_STATE}  无法供应的情况. - {@code VALIDATION_FAILED}  验证错误. - {@code WAREHOUSE_LIMITS_EXCEED}  超越仓库的限制. - {@code SUPPLY_NOT_BELONG_CONTRACTOR}  供应不属于指定的对手. - {@code SUPPLY_NOT_BELONG_COMPANY}  供应不属于指定的公司. - {@code IS_FINALIZED}  无法编辑供应. - {@code SKU_DISTRIBUTION_DISABLED}  组件分配不可用. 运行未找到. 运行过程中出现错误.
     */
    @JsonProperty("error_reasons")
    private List<CargoesCreateErrorsErrorReason> errorReasons;

    /**
     * 验证错误.
     */
    @JsonProperty("items_validation")
    private List<CargoesCreateErrorsItemValidation> itemsValidation;
}
