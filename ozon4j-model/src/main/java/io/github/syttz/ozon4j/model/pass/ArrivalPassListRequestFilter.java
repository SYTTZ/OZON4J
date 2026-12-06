package io.github.syttz.ozon4j.model.pass;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArrivalPassListRequestFilter {

    /**
     * 通过身份验证的过器.
     */
    @JsonProperty("arrival_pass_ids")
    private List<Long> arrivalPassIds;

    /**
     * 进入目的的过器: - {@code FBS_DELIVERY} 出货. - {@code FBS_RETURN} 出货. 如果没有指定参数,则考虑两个目的.
     */
    @JsonProperty("arrival_reason")
    private String arrivalReason;

    /**
     * 选出发货地点.
     */
    @JsonProperty("dropoff_point_ids")
    private List<Long> dropoffPointIds;

    /**
     * 要只有活跃的申请获得许可，请传 {@code true}
     */
    @JsonProperty("only_active_passes")
    private Boolean onlyActivePasses;

    /**
     * 通过 [/v1/warehouse/list]#operation/WarehouseAPI_WarehouseList来获取.
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
