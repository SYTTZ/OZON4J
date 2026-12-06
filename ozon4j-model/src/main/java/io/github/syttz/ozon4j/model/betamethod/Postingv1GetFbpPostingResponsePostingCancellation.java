package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于取消的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv1GetFbpPostingResponsePostingCancellation {

    /**
     * 取消的原因.
     */
    @JsonProperty("cancel_reason")
    private String cancelReason;

    /**
     * 取消发货的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private Long cancelReasonId;

    /**
     * 取消的举措.
     */
    @JsonProperty("cancellation_initiator")
    private String cancellationInitiator;

    /**
     * 这种取消.
     */
    @JsonProperty("cancellation_type")
    private String cancellationType;
}
