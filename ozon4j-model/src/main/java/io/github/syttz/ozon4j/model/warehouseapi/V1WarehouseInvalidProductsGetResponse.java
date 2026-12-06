package io.github.syttz.ozon4j.model.warehouseapi;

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
public class V1WarehouseInvalidProductsGetResponse {

    /**
     * 如果答案是没有所有的商品回来，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 检查结果.
     */
    @JsonProperty("validation_results")
    private List<WarehouseInvalidProductsGetResponseValidationResult> validationResults;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
