package io.github.syttz.ozon4j.model.pricesstocks;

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
public class GetProductInfoStocksResponseStock {

    /**
     * 现在在仓库里.
     */
    @JsonProperty("present")
    private Integer present;

    /**
     * 预定了.
     */
    @JsonProperty("reserved")
    private Integer reserved;

    @JsonProperty("shipment_type")
    private StockShipmentType shipmentType;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 库类型: - {@code fbs} 卖家的库,Ozon力量运输; - {@code rfbs} 卖家的库,卖家的力量运输; - {@code fbo}  Ozon仓库; - {@code fbp} 合伙人的库.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 存储或存储货物的仓库的标识符
     *
     * 已废弃
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
