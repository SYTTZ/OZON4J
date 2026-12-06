package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要在送货之前获得货物折扣的时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TypeTimeOfDay {

    /**
     * 时间.
     */
    @JsonProperty("hours")
    private Integer hours;

    /**
     * 现在,我可以.
     */
    @JsonProperty("minutes")
    private Integer minutes;

    /**
     * 现在,我们可以再来看看.
     */
    @JsonProperty("nanos")
    private Integer nanos;

    /**
     * 现在,我们要去.
     */
    @JsonProperty("seconds")
    private Integer seconds;
}
