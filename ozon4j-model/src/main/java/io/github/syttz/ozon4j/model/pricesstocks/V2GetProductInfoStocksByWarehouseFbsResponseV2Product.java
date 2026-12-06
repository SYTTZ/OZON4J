package io.github.syttz.ozon4j.model.pricesstocks;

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
public class V2GetProductInfoStocksByWarehouseFbsResponseV2Product {

    /**
     * 销售可用的商品数量
     */
    @JsonProperty("free_stock")
    private Long freeStock;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 库存的商品总量
     */
    @JsonProperty("present")
    private Long present;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 储存货物的数量
     */
    @JsonProperty("reserved")
    private Long reserved;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
