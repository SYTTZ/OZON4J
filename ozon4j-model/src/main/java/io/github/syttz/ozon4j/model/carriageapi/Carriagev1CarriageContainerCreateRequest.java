package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerCreateRequest {

    /**
     * 货物位置类型: - {@code box} 盒; - {@code pallet} 托盘.
     */
    @JsonProperty("cargo_type")
    private String cargoType;

    /**
     * 货物量.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("containers_count")
    private Integer containersCount;

    /**
     * 排序类型: - {@code sort} 排序; - {@code non-sort} 未排序.
     */
    @JsonProperty("sort_type")
    private String sortType;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
