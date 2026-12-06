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
public class V3ImportProductsRequestDictionaryValue {

    /**
     * 文件的标识符.
     */
    @JsonProperty("dictionary_value_id")
    private Long dictionaryValueId;

    /**
     * 标签中的值.
     */
    @JsonProperty("value")
    private String value;
}
