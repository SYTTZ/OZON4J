package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 结果是
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv3GetProductListResponseResult {

    /**
     * 商品列表.
     */
    @JsonProperty("items")
    private List<Productv3GetProductListResponseItem> items;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 只是商品.
     *
     * 已废弃
     */
    @JsonProperty("total")
    private Integer total;

    /**
     * 只是商品.
     */
    @JsonProperty("total_items")
    private Long totalItems;
}
