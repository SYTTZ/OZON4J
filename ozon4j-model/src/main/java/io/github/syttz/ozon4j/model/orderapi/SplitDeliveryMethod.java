package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SplitDeliveryMethod {

    /**
     * 运输方式标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    @JsonProperty("delivery_type")
    private DeliveryTypeEnum deliveryType;

    @JsonProperty("logistic_date_range")
    private DeliveryMethodDateRange logisticDateRange;

    @JsonProperty("price")
    private OrderCreateRequestDeliveryPrice price;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("timeslot_id")
    private Long timeslotId;
}
