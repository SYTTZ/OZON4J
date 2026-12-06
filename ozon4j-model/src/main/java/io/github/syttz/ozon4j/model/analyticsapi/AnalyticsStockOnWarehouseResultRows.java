package io.github.syttz.ozon4j.model.analyticsapi;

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
public class AnalyticsStockOnWarehouseResultRows {

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("item_code")
    private String itemCode;

    /**
     * 产品名称在Ozon系统中.
     */
    @JsonProperty("item_name")
    private String itemName;

    /**
     * 在Ozon上可销售的商品数量.
     */
    @JsonProperty("free_to_sell_amount")
    private Long freeToSellAmount;

    /**
     * 确认未来的货物数量.
     */
    @JsonProperty("promised_amount")
    private Long promisedAmount;

    /**
     * 预留的货物数量,用于购买,返回和仓库之间运输.
     */
    @JsonProperty("reserved_amount")
    private Long reservedAmount;

    /**
     * 货物所在的仓仓库名称称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
