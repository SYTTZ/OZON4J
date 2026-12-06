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
public class Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasons {

    /**
     * 交通运输货物位置错误列表: - {@code UNSPECIFIED} 未确定; - {@code CARGO_NOT_FOUND} 交通运输货物位置未找到.
     */
    @JsonProperty("error_reasons")
    private List<Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasonsErrorReasonsEnum> errorReasons;

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("transport_cargo_id")
    private Long transportCargoId;
}
