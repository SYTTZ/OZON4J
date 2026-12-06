package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 模型的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V4GetProductAttributesResponseModelInfo {

    /**
     * 模型标识符.
     */
    @JsonProperty("model_id")
    private Long modelId;

    /**
     * 模型的合并商品数量.
     */
    @JsonProperty("count")
    private Long count;
}
