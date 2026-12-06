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
public class V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest {

    /**
     * 运输速度.
     */
    @JsonProperty("courier_cutoff")
    private V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff courierCutoff;

    /**
     * 时间要组装.
     */
    @JsonProperty("cut_in")
    private V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCutin cutIn;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 交货方式的名称.
     *
     * 长度：最多 100 个字符。
     */
    @JsonProperty("name")
    private String name;

    @JsonProperty("return_settings")
    private V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettings returnSettings;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
