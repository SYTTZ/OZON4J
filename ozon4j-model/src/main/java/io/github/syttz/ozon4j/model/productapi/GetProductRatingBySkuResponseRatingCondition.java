package io.github.syttz.ozon4j.model.productapi;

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
public class GetProductRatingBySkuResponseRatingCondition {

    /**
     * 内容评级分数,即条件的执行.
     */
    @JsonProperty("cost")
    private Double cost;

    /**
     * 描述条件.
     */
    @JsonProperty("description")
    private String description;

    /**
     * 标志着条件已经完成.
     */
    @JsonProperty("fulfilled")
    private Boolean fulfilled;

    /**
     * 条件标识符.
     */
    @JsonProperty("key")
    private String key;
}
