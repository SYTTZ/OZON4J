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
public class ProductGetProductAttributesV3ResponseDictionaryValue {

    /**
     * 字典中的特征标识符.
     */
    @JsonProperty("dictionary_value_id")
    private Long dictionaryValueId;

    /**
     * 商品的特征意义.
     */
    @JsonProperty("value")
    private String value;
}
