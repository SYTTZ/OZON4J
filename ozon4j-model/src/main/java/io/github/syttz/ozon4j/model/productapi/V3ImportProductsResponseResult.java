package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3ImportProductsResponseResult {

    /**
     * 查看产品创建或更新状态的方法 [/v1/product/import/info](#operation/ProductAPI_GetImportProductsInfo).
     */
    @JsonProperty("task_id")
    private Long taskId;
}
