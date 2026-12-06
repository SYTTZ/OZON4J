package io.github.syttz.ozon4j.model.deliveryrfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1PostingFbsTimeslotChangeRestrictionsResponse {

    @JsonProperty("delivery_interval")
    private V1PostingFbsTimeslotChangeRestrictionsDeliveryInterval deliveryInterval;

    /**
     * 剩下的转移数量.
     */
    @JsonProperty("remaining_changes_count")
    private Long remainingChangesCount;
}
