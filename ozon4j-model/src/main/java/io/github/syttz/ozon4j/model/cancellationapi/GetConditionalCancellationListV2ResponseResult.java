package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetConditionalCancellationListV2ResponseResult {

    /**
     * 关于申请取消的确认或拒绝时留下的评论.
     */
    @JsonProperty("approve_comment")
    private String approveComment;

    /**
     * 取消申请的确认或拒绝日期
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("approve_date")
    private OffsetDateTime approveDate;

    /**
     * 申请自动确认的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("auto_approve_date")
    private OffsetDateTime autoApproveDate;

    /**
     * 取消申请的标识符.
     */
    @JsonProperty("cancellation_id")
    private Long cancellationId;

    @JsonProperty("cancellation_initiator")
    private V2CancellationInitiatorEnum cancellationInitiator;

    @JsonProperty("cancellation_reason")
    private GetConditionalCancellationListV2ResponseCancellationReason cancellationReason;

    /**
     * 取消申请的评论,由取消主动人手动输入.
     */
    @JsonProperty("cancellation_reason_message")
    private String cancellationReasonMessage;

    /**
     * 申请取消的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cancelled_at")
    private OffsetDateTime cancelledAt;

    /**
     * 订单的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("order_date")
    private OffsetDateTime orderDate;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 取消申请的前一个标识符. 用于维持反相容性.
     */
    @JsonProperty("source_id")
    private Long sourceId;

    @JsonProperty("state")
    private GetConditionalCancellationListV2ResponseState state;

    /**
     * 交付服务的类型.
     */
    @JsonProperty("tpl_integration_type")
    private String tplIntegrationType;
}
