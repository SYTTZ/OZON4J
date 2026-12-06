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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest {

    /**
     * 作为一个分类的标识符.
     */
    @JsonProperty("child_attribute_id")
    private Long childAttributeId;

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 类目标识符来自 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree).
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 1000。
     *
     * 默认值：100
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 标识器是父母的身份.
     */
    @JsonProperty("parent_attribute_id")
    private Long parentAttributeId;

    /**
     * 方法中的商品类型标识符 [/v1/description-category/tree](#operation/DescriptionCategoryAPI_GetTree).
     */
    @JsonProperty("type_id")
    private Long typeId;
}
