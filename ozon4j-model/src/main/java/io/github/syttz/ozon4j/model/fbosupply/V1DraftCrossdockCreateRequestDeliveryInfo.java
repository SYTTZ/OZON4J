package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于货物的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DraftCrossdockCreateRequestDeliveryInfo {

    @JsonProperty("drop_off_warehouse")
    private V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouse dropOffWarehouse;

    /**
     * 如果是{@code type = PICKUP},则必须设置.&amp;lt;br&amp;gt;&amp;lt;br&amp;gt; 通过 [/v1/warehouse/fbo/seller/list]
     */
    @JsonProperty("seller_warehouse_id")
    private Long sellerWarehouseId;

    @JsonProperty("type")
    private V1DraftCrossdockCreateRequestDeliveryInfoTypeEnum type;
}
