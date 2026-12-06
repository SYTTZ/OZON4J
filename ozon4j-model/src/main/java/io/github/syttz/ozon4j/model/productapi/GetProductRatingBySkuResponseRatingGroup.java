package io.github.syttz.ozon4j.model.productapi;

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
public class GetProductRatingBySkuResponseRatingGroup {

    /**
     * 增加商品内容排名的条件列表.
     */
    @JsonProperty("conditions")
    private List<GetProductRatingBySkuResponseRatingCondition> conditions;

    /**
     * 填写到该类目中最多分数的属性.
     */
    @JsonProperty("improve_at_least")
    private Long improveAtLeast;

    /**
     * 填写这些属性可以增加商品的内容评级.
     */
    @JsonProperty("improve_attributes")
    private List<GetProductRatingBySkuResponseRatingImproveAttribute> improveAttributes;

    /**
     * 团队标识符.
     */
    @JsonProperty("key")
    private String key;

    /**
     * 团队的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 评分是团队中的.
     */
    @JsonProperty("rating")
    private Double rating;

    /**
     * 群体特性对内容排名的影响的百分比.
     */
    @JsonProperty("weight")
    private Double weight;
}
