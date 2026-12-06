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
public class V2WarehouseListV2Response {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 库存列表.
     */
    @JsonProperty("warehouses")
    private List<WarehouseListV2ResponseWarehouse> warehouses;

    /**
     * 如果答案中并非所有重要内容都回来了，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
