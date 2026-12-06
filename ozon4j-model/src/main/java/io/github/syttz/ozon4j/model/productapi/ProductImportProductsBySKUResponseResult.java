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
public class ProductImportProductsBySKUResponseResult {

    /**
     * 进口商品的任务代码.
     */
    @JsonProperty("task_id")
    private Long taskId;

    /**
     * 标识符名单在 Ozon 系统中的商品标识符名单
     */
    @JsonProperty("unmatched_sku_list")
    private List<Long> unmatchedSkuList;
}
