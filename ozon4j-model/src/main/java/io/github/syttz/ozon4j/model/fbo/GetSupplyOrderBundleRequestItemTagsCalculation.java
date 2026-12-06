package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物标签计算的仓库列表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetSupplyOrderBundleRequestItemTagsCalculation {

    /**
     * 货物出货库的标识符.
     */
    @JsonProperty("dropoff_warehouse_id")
    private String dropoffWarehouseId;

    /**
     * 供应仓库身份标识符列表,值不超过25个.
     */
    @JsonProperty("storage_warehouse_ids")
    private List<String> storageWarehouseIds;
}
