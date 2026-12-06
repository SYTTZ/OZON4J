package io.github.syttz.ozon4j.model.productapi;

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
public class ProductGetProductAttributesV4ResponseAttribute {

    /**
     * 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 个特性标识符,支持所输入的特性.例如, 处理器的特性具有所输入的特性 生产者和 L2 Cache.每个输入的特性可能具有多种值.
     */
    @JsonProperty("complex_id")
    private Long complexId;

    /**
     * 具有数值的数量.
     */
    @JsonProperty("values")
    private List<ProductGetProductAttributesV3ResponseDictionaryValue> values;
}
