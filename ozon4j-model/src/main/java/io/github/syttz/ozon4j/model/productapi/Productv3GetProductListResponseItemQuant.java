package io.github.syttz.ozon4j.model.productapi;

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
public class Productv3GetProductListResponseItemQuant {

    /**
     * 货物经济体的标识符.
     */
    @JsonProperty("quant_code")
    private String quantCode;

    /**
     * 量子尺寸.
     */
    @JsonProperty("quant_size")
    private Long quantSize;
}
