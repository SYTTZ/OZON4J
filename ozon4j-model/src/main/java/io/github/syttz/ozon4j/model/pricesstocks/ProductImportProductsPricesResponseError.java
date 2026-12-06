package io.github.syttz.ozon4j.model.pricesstocks;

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
public class ProductImportProductsPricesResponseError {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private String code;

    /**
     * 错误的原因.
     */
    @JsonProperty("message")
    private String message;
}
