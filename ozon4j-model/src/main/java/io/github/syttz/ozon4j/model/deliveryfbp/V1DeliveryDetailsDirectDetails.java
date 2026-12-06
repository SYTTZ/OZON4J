package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 卖家的分类.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DeliveryDetailsDirectDetails {

    @JsonProperty("by_seller_details")
    private DirectDetailsBySellerDetails bySellerDetails;

    @JsonProperty("by_tpl_details")
    private DirectDetailsByTplDetails byTplDetails;

    @JsonProperty("timeslot_details")
    private DirectDetailsTimeslotDetails timeslotDetails;
}
