package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 列表的类目.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsCategoryComparisonRequestFilterCategory {

    /**
     * 类目标识符.
     */
    @JsonProperty("category_id")
    private Integer categoryId;

    @JsonProperty("category_type")
    private Analyticsv1AnalyticsCategoryComparisonRequestFilterCategoryCategoryTypeEnum categoryType;

    /**
     * 要只有销售类目，请传 {@code true}
     */
    @JsonProperty("is_own")
    private Boolean isOwn;
}
