package io.github.syttz.ozon4j.model.reviewapibeta;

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
public class Reviewv1ReviewFirstReviewsCollectionProductListResponse {

    /**
     * 如果卖家有被排除在外的商品.，则为 {@code true}
     */
    @JsonProperty("has_excluded_categories")
    private Boolean hasExcludedCategories;

    /**
     * 如果答复并非所有的商品，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 如果卖家所有商品在排除类目中，则为 {@code true}
     */
    @JsonProperty("is_only_excluded_categories")
    private Boolean isOnlyExcludedCategories;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<Reviewv1ReviewFirstReviewsCollectionProductListResponseItems> items;
}
