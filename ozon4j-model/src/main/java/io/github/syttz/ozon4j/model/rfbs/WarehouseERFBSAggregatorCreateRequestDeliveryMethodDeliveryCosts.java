package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 您愿意支付的运输费用.
 *
 * 注意：文档要求 `max_amount` 必填，但没有给出它的定义，已忽略。
 *
 * 注意：文档要求 `min_amount` 必填，但没有给出它的定义，已忽略。
 *
 * 注意：文档要求 `percent` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseERFBSAggregatorCreateRequestDeliveryMethodDeliveryCosts {

    /**
     * 体重在公斤中是最低的.
     */
    @JsonProperty("min_weight")
    private Long minWeight;

    /**
     * 体重最大的数量是几公斤.
     */
    @JsonProperty("max_weight")
    private Long maxWeight;

    /**
     * 订单的最低价格是小钱.
     */
    @JsonProperty("min_order_price")
    private Long minOrderPrice;

    /**
     * 订单的最高价格是钱.
     */
    @JsonProperty("max_order_price")
    private Long maxOrderPrice;

    /**
     * 价格是钱的.
     */
    @JsonProperty("seller_payment")
    private Long sellerPayment;
}
