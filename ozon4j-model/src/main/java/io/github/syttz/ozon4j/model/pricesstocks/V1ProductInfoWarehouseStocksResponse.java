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
public class V1ProductInfoWarehouseStocksResponse {

    /**
     * 如果设置空,则数据就没有了.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 答案中没有所有商品返回的迹象: - {@code true}  给{@code cursor}的其他值进行一次重复查询; - {@code false} 答案包含所有值.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 关于剩余商品的信息.
     */
    @JsonProperty("stocks")
    private List<ProductInfoWarehouseStocksResponseStocks> stocks;
}
