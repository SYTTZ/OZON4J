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
public class DraftGetWarehouseFboListResponseSearch {

    /**
     * 仓库的地址.
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("coordinates")
    private DraftGetWarehouseFboListResponseCoordinate coordinates;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 仓库,订单点或分类中心的标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    @JsonProperty("warehouse_type")
    private DraftGetWarehouseFboListResponseWarehouseType warehouseType;
}
