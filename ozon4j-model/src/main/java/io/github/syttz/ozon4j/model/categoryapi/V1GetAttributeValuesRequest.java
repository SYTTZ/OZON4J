package io.github.syttz.ozon4j.model.categoryapi;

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
public class V1GetAttributeValuesRequest {

    /**
     * 描述标识符.可以使用 [/v1/description-category/attribute](#operation/DescriptionCategoryAPI_GetAttributes) 来获得.
     */
    @JsonProperty("attribute_id")
    private Long attributeId;

    /**
     * 类目标识符.可以使用 [/v1/description-category/tree]#operation/DescriptionCategoryAPI_GetTree来获取.
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    @JsonProperty("language")
    private LanguageLanguage language;

    /**
     * 如果{@code last_value_id}  10,则答案将由第十一开始的指南.
     */
    @JsonProperty("last_value_id")
    private Long lastValueId;

    /**
     * 答案中的值数: - 最多2000, - 最少1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 商品类型标识符.可以使用 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree) 来获取.
     */
    @JsonProperty("type_id")
    private Long typeId;
}
