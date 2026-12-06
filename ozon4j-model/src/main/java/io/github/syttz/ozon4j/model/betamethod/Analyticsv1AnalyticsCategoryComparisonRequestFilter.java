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
public class Analyticsv1AnalyticsCategoryComparisonRequestFilter {

    /**
     * 仅仅是根据品牌的流通情况才会得到信息.
     */
    @JsonProperty("brand_ids")
    private List<Long> brandIds;

    @JsonProperty("category")
    private Analyticsv1AnalyticsCategoryComparisonRequestFilterCategory category;

    /**
     * 性别: - {@code MALE} 男装; - {@code FEMALE} 女装; - {@code BOYS} 男孩,儿童服装; - {@code GIRLS} 女童,儿童服装. 指定类目的参数 鞋,服装,服饰和配饰和珠宝产品.
     */
    @JsonProperty("clothing_for")
    private List<Analyticsv1AnalyticsCategoryComparisonRequestFilterClothingForEnum> clothingFor;

    @JsonProperty("price_segment")
    private Analyticsv1AnalyticsCategoryComparisonRequestFilterPriceSegment priceSegment;

    /**
     * 只有出售商的流量才能得到信息.
     */
    @JsonProperty("seller_ids")
    private List<Long> sellerIds;
}
