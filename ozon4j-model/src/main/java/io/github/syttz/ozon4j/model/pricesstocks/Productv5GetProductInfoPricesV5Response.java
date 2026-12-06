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
public class Productv5GetProductInfoPricesV5Response {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 商品列表.
     */
    @JsonProperty("items")
    private List<ProductGetProductInfoPricesV5ResponseItem> items;

    /**
     * 列表中的商品数量.
     *
     * 已废弃
     */
    @JsonProperty("total")
    private Integer total;

    /**
     * 列表中的商品数量.
     */
    @JsonProperty("total_items")
    private Long totalItems;
}
