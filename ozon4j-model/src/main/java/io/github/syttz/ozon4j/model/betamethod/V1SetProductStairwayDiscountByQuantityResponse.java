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
public class V1SetProductStairwayDiscountByQuantityResponse {

    /**
     * 如果通过 [/v1/product/stairway-discount/by-quantity/get](#operation/ProductAPI_GetProductStairwayDiscountByQuantity) 来查看所发生的折扣变化结果，则为 {@code true}
     */
    @JsonProperty("accepted")
    private Boolean accepted;

    /**
     * 错误的描述.
     */
    @JsonProperty("errors")
    private List<V1SetProductStairwayDiscountByQuantityResponseError> errors;

    /**
     * 警告的描述.
     */
    @JsonProperty("warnings")
    private List<V1SetProductStairwayDiscountByQuantityResponseError> warnings;
}
