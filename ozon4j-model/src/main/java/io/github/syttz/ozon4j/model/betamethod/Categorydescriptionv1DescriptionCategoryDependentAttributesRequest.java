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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesRequest {

    /**
     * 类目标识符来自 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree).
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 方法中的商品类型标识符 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree).
     */
    @JsonProperty("type_id")
    private Long typeId;
}
