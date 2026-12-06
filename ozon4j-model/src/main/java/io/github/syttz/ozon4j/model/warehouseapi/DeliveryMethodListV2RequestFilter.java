package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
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
public class DeliveryMethodListV2RequestFilter {

    /**
     * 运输方式的标识符.
     */
    @JsonProperty("delivery_method_ids")
    private List<Long> deliveryMethodIds;

    /**
     * 交货服务的标识符.
     */
    @JsonProperty("provider_ids")
    private List<Long> providerIds;

    /**
     * 运输方法状态: - {@code NEW} 创建, - {@code EDITED} 编辑, - {@code ACTIVE} 活跃, - {@code DISABLED} 不活跃, - {@code WAITING} 在检查中, - {@code BROKEN} 有错误.
     *
     * 默认值：NEW
     */
    @JsonProperty("status")
    private List<FilterStatusEnum> status;

    /**
     * 通过 [/v2/warehouse/list] (#operation/WarehouseListV2) 获取仓库标识符.
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
