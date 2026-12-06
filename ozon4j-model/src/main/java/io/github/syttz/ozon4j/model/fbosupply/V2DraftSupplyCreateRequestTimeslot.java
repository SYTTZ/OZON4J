package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2DraftSupplyCreateRequestTimeslot {

    /**
     * 时间段开始.
     */
    @JsonProperty("from_in_timezone")
    private String fromInTimezone;

    /**
     * 时间段结束.
     */
    @JsonProperty("to_in_timezone")
    private String toInTimezone;
}
