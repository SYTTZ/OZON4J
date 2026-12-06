package io.github.syttz.ozon4j.model.betamethod;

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
public class Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilterDescriptionCategory {

    /**
     * 通过 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取
     */
    @JsonProperty("category_id")
    private Long categoryId;

    /**
     * 通过 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取
     */
    @JsonProperty("children_category_id")
    private Long childrenCategoryId;

    /**
     * 获取使用 [/v1/description-category/tree]
     */
    @JsonProperty("type_id")
    private Long typeId;
}
