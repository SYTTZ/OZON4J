package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 选器可以查找运输方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryMethodListRequestFilter {

    /**
     * 交货服务的标识符.
     */
    @JsonProperty("provider_id")
    private Long providerId;

    /**
     * 运输方式状态: - {@code NEW} 创建, - {@code EDITED} 编辑, - {@code ACTIVE} 活跃, - {@code DISABLED} 不活跃.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 仓库标识符.可以使用 [/v1/warehouse/list ](#operation/WarehouseAPI_WarehouseList) 来获取.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
