package io.github.syttz.ozon4j.model.fbowarehouse;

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
public class V1WarehouseOZONListRequest {

    /**
     * 子库类型: - {@code FULL_FILLMENT}
     */
    @JsonProperty("warehouse_types")
    private List<V1WarehouseOZONListRequestWarehouseTypeEnum> warehouseTypes;
}
