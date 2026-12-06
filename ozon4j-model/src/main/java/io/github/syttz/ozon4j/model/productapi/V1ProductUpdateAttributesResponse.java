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
public class V1ProductUpdateAttributesResponse {

    /**
     * 为了查看更新状态,请输入到 [/v1/product/import/info]#operation/ProductAPI_GetImportProductsInfo) 方法.
     */
    @JsonProperty("task_id")
    private Long taskId;
}
