package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CargoesCreateErrorsItemValidation {

    /**
     * 获取使用 [/v3/product/info/list]
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 货物站的钥匙.
     */
    @JsonProperty("cargo_key")
    private String cargoKey;

    /**
     * 量子尺寸.
     */
    @JsonProperty("quant")
    private Integer quant;

    @JsonProperty("type")
    private ItemValidationErrorType type;
}
