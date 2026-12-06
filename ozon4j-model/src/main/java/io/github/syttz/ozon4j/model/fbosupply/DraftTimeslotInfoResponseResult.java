package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间段信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DraftTimeslotInfoResponseResult {

    @JsonProperty("drop_off_warehouse_timeslots")
    private ResultDropOffWarehouseTimeslots dropOffWarehouseTimeslots;

    /**
     * 时间开始的日期.
     */
    @JsonProperty("requested_date_from")
    private String requestedDateFrom;

    /**
     * 时间结束日期.
     */
    @JsonProperty("requested_date_to")
    private String requestedDateTo;
}
