package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品模型信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseModelInfo {

    /**
     * 应对货物数量.
     */
    @JsonProperty("count")
    private Long count;

    /**
     * 商品模型标识符.
     */
    @JsonProperty("model_id")
    private Long modelId;
}
