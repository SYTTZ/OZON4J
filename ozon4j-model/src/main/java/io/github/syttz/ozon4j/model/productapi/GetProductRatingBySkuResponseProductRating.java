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
public class GetProductRatingBySkuResponseProductRating {

    /**
     * 标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品内容评级: 0 到 100 个.
     */
    @JsonProperty("rating")
    private Double rating;

    /**
     * 内容评级的特征组.
     */
    @JsonProperty("groups")
    private List<GetProductRatingBySkuResponseRatingGroup> groups;
}
