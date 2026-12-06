package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于自动调试申请的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaskAutoModeratedInfo {

    /**
     * 获得最高折扣.
     */
    @JsonProperty("max_percent")
    private Double maxPercent;

    /**
     * 价格在申请中.
     */
    @JsonProperty("max_price")
    private Double maxPrice;

    /**
     * 获得批准的最低折扣.
     */
    @JsonProperty("min_percent")
    private Double minPercent;

    /**
     * 最低的价格是通过.
     */
    @JsonProperty("min_price")
    private Double minPrice;
}
