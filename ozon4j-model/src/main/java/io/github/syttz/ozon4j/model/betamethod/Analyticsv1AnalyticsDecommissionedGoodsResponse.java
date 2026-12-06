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
public class Analyticsv1AnalyticsDecommissionedGoodsResponse {

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<Analyticsv1AnalyticsDecommissionedGoodsResponseItem> items;

    /**
     * 剩余的商品数量,可以收取的代价.
     */
    @JsonProperty("total_count")
    private Integer totalCount;
}
