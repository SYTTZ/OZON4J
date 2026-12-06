package io.github.syttz.ozon4j.model.deliveryapi;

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
public class V1DeliveryCheckoutRequest {

    /**
     * 买家的电话号码.
     */
    @JsonProperty("buyer_phone")
    private String buyerPhone;

    @JsonProperty("delivery_schema")
    private V2DeliveryCheckoutRequestV2DeliverySchemaEnum deliverySchema;

    @JsonProperty("delivery_type")
    private V1DeliveryCheckoutRequestDeliveryType deliveryType;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<V1DeliveryCheckoutRequestItem> items;
}
