package io.github.syttz.ozon4j.model.premium;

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
public class V1SearchQueriesTextResponseSearchQuery {

    /**
     * 增加至少一个商品的买家数量.
     */
    @JsonProperty("add_to_cart")
    private Double addToCart;

    /**
     * 商品的平均价格是卢布.
     */
    @JsonProperty("avg_price")
    private Double avgPrice;

    /**
     * 根据此请求搜索商品的买家数量.
     */
    @JsonProperty("client_count")
    private Double clientCount;

    /**
     * 增加至少一个商品的消费者比例.
     */
    @JsonProperty("conversion_to_cart")
    private Double conversionToCart;

    /**
     * 商品查询量.
     */
    @JsonProperty("items_views")
    private Double itemsViews;

    /**
     * 查询号码.
     */
    @JsonProperty("query")
    private String query;

    /**
     * 根据此查询,买家查看的平均销售人员数量.
     */
    @JsonProperty("sellers_count")
    private Double sellersCount;
}
