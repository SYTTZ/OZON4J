package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AnalyticsManageStocksRequestFilter {

    /**
     * 在Ozon系统中的商品标识符
     */
    @JsonProperty("skus")
    private List<Long> skus;

    /**
     * 存储库存的商品类型: - {@code STOCK_TYPE_VALID} 有效流动. 剩下的商品可供销售. - {@code STOCK_TYPE_WAITING_DOCS} 主要流动. 剩下的商品,Ozon不能销售,直到卖家向 Ozon 发送必须标记的文件. 货物将在签署文件时进入有效流动. - {@code STOCK_TYPE_EXPIRING} 预售. 剩下的货物,但使用期限没有正式过期. - {@code STOCK_TYPE_DEFECT} 婚姻.剩下的货物,但在Ozon仓库中损坏.
     */
    @JsonProperty("stock_types")
    private List<V1AnalyticsManageStocksRequestFilterStocktypesItem> stockTypes;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
