package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 现在,我们已经取消了.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CancellationState {

    @JsonProperty("cancellation_error")
    private CancellationStateCancellationError cancellationError;

    @JsonProperty("cancellation_status")
    private V1CancellationStateStatus cancellationStatus;
}
