package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 价格范围.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsCategoryComparisonRequestFilterPriceSegment {

    /**
     * 范围的开始.
     *
     * 取值范围：最小值 1，最大值 30。
     */
    @JsonProperty("from")
    private Integer from;

    /**
     * 距离范围的尽头.
     *
     * 取值范围：最小值 1，最大值 30。
     */
    @JsonProperty("to")
    private Integer to;
}
