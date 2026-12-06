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
public class V1WarehouseWithInvalidProductsResponse {

    /**
     * 存储器标识符列表,至少有1件无法从仓库中运送的商品.
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
