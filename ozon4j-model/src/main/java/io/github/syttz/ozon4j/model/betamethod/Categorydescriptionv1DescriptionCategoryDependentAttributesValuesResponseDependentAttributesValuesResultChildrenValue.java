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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponseDependentAttributesValuesResultChildrenValue {

    /**
     * 后属特征的意义.
     */
    @JsonProperty("child_value")
    private String childValue;

    /**
     * 后属特征的值标识符.
     */
    @JsonProperty("child_value_id")
    private Long childValueId;
}
