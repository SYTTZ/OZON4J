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
public class V4GetProductInfoStocksResponse {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<V4GetProductInfoStocksResponseItem> items;

    /**
     * 剩余信息的独一无二商品数量
     *
     * 已废弃
     */
    @JsonProperty("total")
    private Integer total;

    /**
     * 剩余信息的独一无二商品数量
     */
    @JsonProperty("total_items")
    private Long totalItems;
}
