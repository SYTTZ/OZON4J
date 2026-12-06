package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFBSReturnMileInfoRequest {

    /**
     * 仓库标识符.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
