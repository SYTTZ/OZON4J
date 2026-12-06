package io.github.syttz.ozon4j.model.betamethod;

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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponseDependentAttributesValuesResult {

    /**
     * 关于子公司的特征信息.
     */
    @JsonProperty("children")
    private List<Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponseDependentAttributesValuesResultChildrenValue> children;

    /**
     * 父母的特征的重要性.
     */
    @JsonProperty("parent_value")
    private String parentValue;

    /**
     * 标识器是父母特征的值.
     */
    @JsonProperty("parent_value_id")
    private Long parentValueId;
}
