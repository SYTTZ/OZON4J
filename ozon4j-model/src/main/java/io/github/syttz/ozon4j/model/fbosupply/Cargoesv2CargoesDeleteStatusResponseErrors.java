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
public class Cargoesv2CargoesDeleteStatusResponseErrors {

    /**
     * 卸载时出现错误.
     */
    @JsonProperty("cargo_error_reasons")
    private List<Cargoesv2CargoesDeleteStatusResponseErrorsCargoErrorReasons> cargoErrorReasons;

    /**
     * 输送错误: - {@code UNSPECIFIED} 未确定; - {@code SUPPLY_NOT_FOUND} 未找到; - {@code CANT_DELETE_ALL_CARGOES} 不能删除所有货物; - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR} 不属于您的法律人员; - {@code SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY} 不属于您的办公室; - {@code SUPPLY_CARGOES_IS_FINALIZED} 无法删除输送货物; - {@code SUPPLY_CARGOES_LOCKED} 其他过程阻止了输送货物编辑; - {@code OPERATION_NOT_FOUND} 未找到操作; - {@code ETTN_IS_UPLOADED} 电子电脑记录记录下载; - ZZX109X 不能删除所有交通货物; - ZZX110 未知
     */
    @JsonProperty("supply_error_reasons")
    private List<Cargoesv2CargoesDeleteStatusResponseErrorsSupplyErrorReasonsEnum> supplyErrorReasons;

    /**
     * 移动运输货物的错误.
     */
    @JsonProperty("transport_cargo_error_reasons")
    private List<Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasons> transportCargoErrorReasons;
}
