package io.github.syttz.ozon4j.model.orderapi;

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
public class V1OrderCreateRequest {

    @JsonProperty("buyer")
    private OrderCreateRequestBuyer buyer;

    @JsonProperty("delivery")
    private OrderCreateRequestDelivery delivery;

    @JsonProperty("delivery_schema")
    private OrderCreateRequestV2DeliverySchemaEnum deliverySchema;

    @JsonProperty("recipient")
    private OrderCreateRequestRecipient recipient;

    /**
     * 关于货物信息.
     */
    @JsonProperty("splits")
    private List<OrderCreateRequestSplit> splits;
}
