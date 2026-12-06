package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class Fbpv1DeliveryDetails {

    @JsonProperty("direct_details")
    private V1DeliveryDetailsDirectDetails directDetails;

    @JsonProperty("drop_off_point")
    private DeliveryDetailsDropOffPointDetails dropOffPoint;

    @JsonProperty("pickup_details")
    private V1DeliveryDetailsPickUpDetails pickupDetails;

    @JsonProperty("supply_type")
    private DeliveryDetailsSupplyType supplyType;
}
