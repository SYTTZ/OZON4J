package io.github.syttz.ozon4j.model.deliveryfbpdraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1fbpDeliveryDetails {

    @JsonProperty("direct_details")
    private io.github.syttz.ozon4j.model.deliveryfbp.V1DeliveryDetailsDirectDetails directDetails;

    @JsonProperty("drop_off_point")
    private io.github.syttz.ozon4j.model.deliveryfbp.DeliveryDetailsDropOffPointDetails dropOffPoint;

    @JsonProperty("pickup_details")
    private io.github.syttz.ozon4j.model.deliveryfbp.V1DeliveryDetailsPickUpDetails pickupDetails;

    @JsonProperty("supply_type")
    private io.github.syttz.ozon4j.model.deliveryfbp.DeliveryDetailsSupplyType supplyType;
}
