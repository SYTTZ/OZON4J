package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于货物的信息.
 *
 * 以下字段组至少提供一组：`courier`；`pick_up`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreateRequestDelivery {

    @JsonProperty("courier")
    private DeliveryCourier courier;

    @JsonProperty("pick_up")
    private DeliveryPickUp pickUp;
}
