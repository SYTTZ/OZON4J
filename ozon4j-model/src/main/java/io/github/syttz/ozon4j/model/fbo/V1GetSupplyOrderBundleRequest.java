package io.github.syttz.ozon4j.model.fbo;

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
public class V1GetSupplyOrderBundleRequest {

    /**
     * 供应物品组合的标识符.
     */
    @JsonProperty("bundle_ids")
    private List<String> bundleIds;

    /**
     * 要按增长排序，请传 {@code true}
     */
    @JsonProperty("is_asc")
    private Boolean isAsc;

    @JsonProperty("item_tags_calculation")
    private GetSupplyOrderBundleRequestItemTagsCalculation itemTagsCalculation;

    /**
     * 在页面上,最后一个 SKU 值的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 页面上的商品数量.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 搜索请求,例如:按名称,文章或 SKU.
     */
    @JsonProperty("query")
    private String query;

    @JsonProperty("sort_field")
    private V1ItemSortField sortField;
}
