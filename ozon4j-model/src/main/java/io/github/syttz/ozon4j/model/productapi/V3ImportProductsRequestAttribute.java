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
public class V3ImportProductsRequestAttribute {

    /**
     * 个特性标识符,支持所输入的特性.例如, 处理器的特性有所输入的特性 生产者, L2 Cache等.每个输入的特性可能具有多种值.
     */
    @JsonProperty("complex_id")
    private Long complexId;

    /**
     * 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 定义值的数组.
     */
    @JsonProperty("values")
    private List<V3ImportProductsRequestDictionaryValue> values;
}
