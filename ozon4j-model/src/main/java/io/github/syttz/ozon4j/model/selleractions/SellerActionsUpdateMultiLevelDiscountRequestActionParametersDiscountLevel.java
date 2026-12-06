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
public class SellerActionsUpdateMultiLevelDiscountRequestActionParametersDiscountLevel {

    /**
     * 价格的比例.
     */
    @JsonProperty("discount_value")
    private Double discountValue;

    /**
     * 订单的最低限度.
     */
    @JsonProperty("order_amount")
    private Double orderAmount;
}
