package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间的最小限度.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MinPeriodsPeriod {

    /**
     * 时间.
     */
    @JsonProperty("hours")
    private Integer hours;

    /**
     * 现在,我们要去.
     */
    @JsonProperty("minutes")
    private Integer minutes;
}
