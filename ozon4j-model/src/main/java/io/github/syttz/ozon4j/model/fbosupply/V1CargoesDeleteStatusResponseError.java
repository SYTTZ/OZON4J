package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 清除货物时发生的错误列表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CargoesDeleteStatusResponseError {

    /**
     * 卸载时出现错误.
     */
    @JsonProperty("cargo_error_reasons")
    private List<V1CargoesDeleteStatusResponseErrorCargoErrorReason> cargoErrorReasons;

    /**
     * 输送错误列表: - {@code SUPPLY_NOT_FOUND}  输送未找到, - {@code CANT_DELETE_ALL_CARGOES}  无法删除所有货物, - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR} 不属于您的法律人, - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY} 不属于您的办公室, - {@code SUPPLY_CARGOES_IS_FINALIZED}  输送货物无法编辑, - {@code SUPPLY_CARGOES_LOCKED}  其他过程阻止了输送货物编辑, - {@code OPERATION_NOT_FOUND}  操作未找到.
     */
    @JsonProperty("supply_error_reasons")
    private List<V1CargoesDeleteStatusResponseErrorSupplyErrorReasonEnum> supplyErrorReasons;
}
