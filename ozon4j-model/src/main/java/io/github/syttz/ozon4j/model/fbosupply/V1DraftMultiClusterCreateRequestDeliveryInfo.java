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
public class V1DraftMultiClusterCreateRequestDeliveryInfo {

    @JsonProperty("drop_off_warehouse")
    private V1DraftMultiClusterCreateRequestDeliveryInfoDropOffWarehouse dropOffWarehouse;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("seller_warehouse_id")
    private Long sellerWarehouseId;

    @JsonProperty("type")
    private V1DraftMultiClusterCreateRequestDeliveryInfoTypeEnum type;
}
