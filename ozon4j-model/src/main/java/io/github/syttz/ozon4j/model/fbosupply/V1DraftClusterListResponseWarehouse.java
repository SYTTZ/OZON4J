package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1DraftClusterListResponseWarehouse {

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 库类型: - {@code FULL_FILLMENT}
     */
    @JsonProperty("type")
    private V1DraftClusterListResponseWarehouseType type;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
