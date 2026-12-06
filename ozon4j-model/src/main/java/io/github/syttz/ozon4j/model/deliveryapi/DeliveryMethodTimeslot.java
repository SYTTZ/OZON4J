package io.github.syttz.ozon4j.model.deliveryapi;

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
public class DeliveryMethodTimeslot {

    @JsonProperty("client_date_range")
    private ClientTimeslotDateRange clientDateRange;

    @JsonProperty("logistic_date_range")
    private LogisticTimeslotDateRange logisticDateRange;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("timeslot_id")
    private Long timeslotId;
}
