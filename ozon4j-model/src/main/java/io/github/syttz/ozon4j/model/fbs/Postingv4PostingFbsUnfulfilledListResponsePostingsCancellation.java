package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsCancellation {

    /**
     * 如果取消影响了卖家的评级，则为 {@code true}
     */
    @JsonProperty("affect_cancellation_rating")
    private Boolean affectCancellationRating;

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
     * 取消的倡议者: - {@code Продавец}, - {@code Клиент}, - {@code Покупатель}, - {@code Ozon}, - {@code Система}, - {@code Служба доставки}.
     */
    @JsonProperty("cancellation_initiator")
    private String cancellationInitiator;

    /**
     * 取消类型: - 销售者取消{@code seller} ; - 买家取消{@code client}或{@code customer} ; - 取消{@code ozon}  Ozon取消; - 取消{@code system} 由系统取消; - 取消{@code delivery}  送货服务.
     */
    @JsonProperty("cancellation_type")
    private String cancellationType;

    /**
     * 如果发送完成后取消，则为 {@code true}
     */
    @JsonProperty("cancelled_after_ship")
    private Boolean cancelledAfterShip;
}
