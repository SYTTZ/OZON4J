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
public class V1GetAttributesResponseAttribute {

    /**
     * 字典属性值取决于类目的标志: - {@code true} 属性对每个类目的不同值. - {@code false} 属性对所有类目的相同值.
     */
    @JsonProperty("category_dependent")
    private Boolean categoryDependent;

    /**
     * 描述了特征.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 文件的标识符.
     */
    @JsonProperty("dictionary_id")
    private Long dictionaryId;

    /**
     * 标识符的组.
     */
    @JsonProperty("group_id")
    private Long groupId;

    /**
     * 标志组的名称.
     */
    @JsonProperty("group_name")
    private String groupName;

    /**
     * 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 面积属性: 面积属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性: 属性属性属性. ,这不是一个方面,可以随时改变.
     */
    @JsonProperty("is_aspect")
    private Boolean isAspect;

    /**
     * 如果特征是一个值的集合,
     */
    @JsonProperty("is_collection")
    private Boolean isCollection;

    /**
     * 必须的特征: - {@code true} 必须的特征, - {@code false} 不能指定的特征.
     */
    @JsonProperty("is_required")
    private Boolean isRequired;

    /**
     * 他们的名字.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 标志性类型.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 复杂属性标识符.
     */
    @JsonProperty("attribute_complex_id")
    private Long attributeComplexId;

    /**
     * 属性值的最大数量.
     */
    @JsonProperty("max_value_count")
    private Long maxValueCount;

    /**
     * 标志是综合特征 值集: - {@code true},如果综合特征 值集, - {@code false},如果综合特征 值.
     */
    @JsonProperty("complex_is_collection")
    private Boolean complexIsCollection;
}
