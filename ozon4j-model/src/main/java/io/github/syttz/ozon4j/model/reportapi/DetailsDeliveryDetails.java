package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 订单.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetailsDeliveryDetails {

    /**
     * 总额.
     */
    @JsonProperty("total")
    private Double total;

    /**
     * 商品的购买金额,包括佣金.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 处理和运输费用.
     */
    @JsonProperty("delivery_services")
    private DetailsServices deliveryServices;
}
