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
public class ProductGetImportProductsInfoRequest {

    /**
     * 进口产品任务代码可以通过 [/v3/product/import]#operation/ProductAPI_ImportProductsV3获取.
     */
    @JsonProperty("task_id")
    private Long taskId;
}
