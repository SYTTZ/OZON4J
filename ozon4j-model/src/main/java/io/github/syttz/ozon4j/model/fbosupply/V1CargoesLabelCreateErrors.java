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
public class V1CargoesLabelCreateErrors {

    /**
     * 错误的原因: - {@code INVALID_STATE}  无法供应的情况. - {@code OPERATION_NOT_FOUND}  运营未找到. - {@code OPERATION_FAILED}  运营未找到. - {@code SUPPLY_NOT_BELONG_CONTRACTOR}  代价者不符合供应. - {@code SUPPLY_NOT_BELONG_COMPANY}  公司不符合供应. - {@code SUPPLY_IS_EMPTY}  没有货物. - {@code CARGOES_NOT_FOUND}  货物没有找到.
     */
    @JsonProperty("error_reasons")
    private List<V1CargoesLabelCreateErrorsErrorReason> errorReasons;
}
