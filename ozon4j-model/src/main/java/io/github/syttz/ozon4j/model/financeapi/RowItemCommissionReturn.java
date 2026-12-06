package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收回货物的佣金.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RowItemCommissionReturn {

    /**
     * 金额.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 分,可以得到.
     */
    @JsonProperty("bonus")
    private Double bonus;

    /**
     * 收费和价格,最后的委员会.
     */
    @JsonProperty("commission")
    private Double commission;

    /**
     * 为了在2024年4月30日之前的报道,
     */
    @JsonProperty("compensation")
    private Double compensation;

    /**
     * 价格是每张.
     */
    @JsonProperty("price_per_instance")
    private Double pricePerInstance;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 基本的子奖励.
     */
    @JsonProperty("standard_fee")
    private Double standardFee;

    /**
     * 合伙人忠诚度机制家的支付:绿色价格.
     */
    @JsonProperty("bank_coinvestment")
    private Double bankCoinvestment;

    /**
     * 根据合作伙伴忠诚度的机制,
     */
    @JsonProperty("stars")
    private Double stars;

    /**
     * 合伙人忠诚度机制家的支付
     */
    @JsonProperty("pick_up_point_coinvestment")
    private Double pickUpPointCoinvestment;

    /**
     * 现在我们要计算.
     */
    @JsonProperty("total")
    private Double total;
}
