package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsUpdateDiscountWithConditionRequest {

    /**
     * 查看该参数的值,使用 [/v1/seller-actions/list]
     */
    @JsonProperty("action_id")
    private Long actionId;

    @JsonProperty("action_parameters")
    private V1SellerActionsUpdateDiscountWithConditionRequestActionParameters actionParameters;
}
