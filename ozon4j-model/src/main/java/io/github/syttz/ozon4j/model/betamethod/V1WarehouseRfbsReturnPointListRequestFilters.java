package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 选器可以查找回归点.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseRfbsReturnPointListRequestFilters {

    /**
     * 返回点的地址.
     *
     * 长度：最多 150 个字符。
     */
    @JsonProperty("address")
    private String address;

    @JsonProperty("coordinates")
    private V1WarehouseRfbsReturnPointListRequestFiltersCoordinates coordinates;

    /**
     * 国家的代码是ISO 2格式的.
     *
     * 长度：最多 2 个字符。
     */
    @JsonProperty("country_code")
    private String countryCode;

    /**
     * 返回点的标识符.
     */
    @JsonProperty("ids")
    private List<Long> ids;

    /**
     * 返回点类型: - {@code PVZ} 订单发送点; - {@code PPZ} 订单接收点.
     */
    @JsonProperty("types")
    private List<V1WarehouseRfbsReturnPointListRequestFiltersTypesEnum> types;

    /**
     * 仓库标识符. 如果需要收回库存更新点,请传递.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
