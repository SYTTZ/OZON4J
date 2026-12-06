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
public class V1ProductGetRelatedSKUResponse {

    /**
     * 相关的 SKU 信息
     */
    @JsonProperty("items")
    private List<V1ProductGetRelatedSKUResponseItem> items;

    /**
     * 错误.
     */
    @JsonProperty("errors")
    private List<V1ProductGetRelatedSKUResponseError> errors;
}
