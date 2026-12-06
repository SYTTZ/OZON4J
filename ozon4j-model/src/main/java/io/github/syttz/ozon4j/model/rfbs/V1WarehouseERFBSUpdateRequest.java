package io.github.syttz.ozon4j.model.rfbs;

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
public class V1WarehouseERFBSUpdateRequest {

    /**
     * 如果车库上可用，则为 {@code true}
     *
     * 默认值：false
     */
    @JsonProperty("is_auto_assembly")
    private Boolean isAutoAssembly;

    /**
     * 订单的最低价格.
     */
    @JsonProperty("min_order_value")
    private Long minOrderValue;

    /**
     * 仓库名称.
     *
     * 长度：最多 100 个字符。
     */
    @JsonProperty("name")
    private String name;

    /**
     * 库存电话号码.
     *
     * 格式：+7(XXX)XXX-XX-XX
     */
    @JsonProperty("phone")
    private String phone;

    @JsonProperty("timetable_warehouse")
    private V1WarehouseERFBSUpdateRequestTimetableWarehouse timetableWarehouse;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
