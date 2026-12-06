package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 限制更新时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfoLimitations {

    /**
     * 交货间隔变化数量
     */
    @JsonProperty("changes_count")
    private Long changesCount;

    /**
     * 剩下的可用变化时间.
     */
    @JsonProperty("changes_limit")
    private Long changesLimit;
}
