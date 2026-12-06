package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 注意：文档要求 `quant_size` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv2ProductsStocksRequestStock {

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 没有保留的商品的货物数量.
     */
    @JsonProperty("stock")
    private Long stock;

    /**
     * 仓库标识符来自 [/v1/warehouse/list](#operation/WarehouseAPI_WarehouseList).
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
