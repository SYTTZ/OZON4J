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
public class V1CargoesDeleteStatusResponseErrorCargoErrorReason {

    /**
     * 货物位置标识符.
     */
    @JsonProperty("cargo_id")
    private Long cargoId;

    /**
     * 如果是{@code CARGO_NOT_FOUND}值,则货物位置没有找到.
     */
    @JsonProperty("error_reasons")
    private List<V1CargoesDeleteStatusResponseErrorCargoErrorReasonErrorReasonEnum> errorReasons;
}
