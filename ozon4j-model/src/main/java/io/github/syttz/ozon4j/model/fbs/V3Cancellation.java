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
public class V3Cancellation {

    /**
     * 如果取消影响了卖家的评级,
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
     * 取消的倡议者: - {@code Продавец}, - {@code Клиент}或 {@code покупатель}, - {@code Ozon}, - {@code Система}, - {@code Служба доставки}.
     */
    @JsonProperty("cancellation_initiator")
    private String cancellationInitiator;

    /**
     * 取消发货的类型: - 卖家取消了{@code seller}; - 买方取消了{@code client}或{@code customer}; -  Ozon取消了{@code ozon}; - 系统取消了{@code system}; - 送货服务取消了{@code delivery}.
     */
    @JsonProperty("cancellation_type")
    private String cancellationType;

    /**
     * 如果取消后的发送组装  {@code true}.
     */
    @JsonProperty("cancelled_after_ship")
    private Boolean cancelledAfterShip;
}
