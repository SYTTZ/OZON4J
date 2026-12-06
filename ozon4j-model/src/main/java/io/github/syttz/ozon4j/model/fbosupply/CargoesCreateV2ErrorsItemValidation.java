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
public class CargoesCreateV2ErrorsItemValidation {

    /**
     * 货物站的钥匙.
     */
    @JsonProperty("cargo_key")
    private String cargoKey;

    /**
     * 条纹或商品条款.
     */
    @JsonProperty("item")
    private String item;

    /**
     * 量子尺寸.
     */
    @JsonProperty("quant")
    private Integer quant;

    @JsonProperty("type")
    private ItemValidationErrorType type;
}
