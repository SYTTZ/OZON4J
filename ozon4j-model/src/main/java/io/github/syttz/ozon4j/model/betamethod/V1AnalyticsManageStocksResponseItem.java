package io.github.syttz.ozon4j.model.betamethod;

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
public class V1AnalyticsManageStocksResponseItem {

    /**
     * 剩下的缺陷,一块.
     */
    @JsonProperty("defect_stock_count")
    private Long defectStockCount;

    /**
     * 剩余的商品,
     */
    @JsonProperty("expiring_stock_count")
    private Long expiringStockCount;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 剩下的商品可供出售.
     */
    @JsonProperty("valid_stock_count")
    private Long validStockCount;

    /**
     * 剩下的商品,等待文件.
     */
    @JsonProperty("waitingdocs_stock_count")
    private Long waitingdocsStockCount;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
