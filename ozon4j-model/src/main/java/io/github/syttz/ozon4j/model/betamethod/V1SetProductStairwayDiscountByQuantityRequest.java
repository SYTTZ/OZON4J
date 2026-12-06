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
public class V1SetProductStairwayDiscountByQuantityRequest {

    /**
     * 关于商品量折扣的信息.
     */
    @JsonProperty("stairways")
    private List<V1SetProductStairwayDiscountByQuantityRequestStairways> stairways;

    /**
     * 让{@code true}忽略警告,并获得折扣.
     */
    @JsonProperty("suppress_warnings")
    private Boolean suppressWarnings;
}
