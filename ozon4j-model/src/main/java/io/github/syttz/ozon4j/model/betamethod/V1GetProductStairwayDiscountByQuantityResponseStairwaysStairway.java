package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于数量折扣的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetProductStairwayDiscountByQuantityResponseStairwaysStairway {

    /**
     * 关于折扣水平的信息.
     */
    @JsonProperty("steps")
    private List<V1GetProductStairwayDiscountByQuantityResponseStairwaysStairwayStep> steps;
}
