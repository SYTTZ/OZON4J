package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 否则可能会被取消.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CarriageCarriageGetResponseCancelAvailability {

    /**
     * 如果运输可以取消，则为 {@code true}
     */
    @JsonProperty("is_cancel_available")
    private Boolean isCancelAvailable;

    /**
     * 原因是不能取消运输.
     */
    @JsonProperty("reason")
    private String reason;
}
