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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesResponseDependentAttributes {

    /**
     * 作为一个分类的标识符.
     */
    @JsonProperty("child_attribute_id")
    private Long childAttributeId;

    /**
     * 标识器是父母的身份.
     */
    @JsonProperty("parent_attribute_id")
    private Long parentAttributeId;
}
