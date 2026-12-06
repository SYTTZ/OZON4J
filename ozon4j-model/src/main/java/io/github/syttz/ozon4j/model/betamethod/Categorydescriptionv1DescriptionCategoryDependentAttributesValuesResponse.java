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
public class Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 关于依赖特征的信息.
     */
    @JsonProperty("result")
    private List<Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponseDependentAttributesValuesResult> result;
}
