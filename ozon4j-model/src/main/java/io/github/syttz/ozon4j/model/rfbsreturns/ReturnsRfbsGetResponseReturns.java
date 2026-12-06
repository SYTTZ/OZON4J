package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 申请的数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsRfbsGetResponseReturns {

    /**
     * 申请可用的行动数据.
     */
    @JsonProperty("available_actions")
    private List<ReturnsRfbsGetV2ResponseAvailableAction> availableActions;

    /**
     * 买家的姓名.
     *
     * 已废弃
     */
    @JsonProperty("client_name")
    private String clientName;

    /**
     * 商品照片中的链接.
     */
    @JsonProperty("client_photo")
    private List<String> clientPhoto;

    @JsonProperty("client_return_method_type")
    private ReturnsRfbsGetV2ResponseClientReturnMethodType clientReturnMethodType;

    /**
     * 买家的评论.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * 申请的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    @JsonProperty("product")
    private V2Product product;

    /**
     * 关于拒绝申请的评论.
     */
    @JsonProperty("rejection_comment")
    private String rejectionComment;

    /**
     * 申请拒绝理由的数据.
     */
    @JsonProperty("rejection_reason")
    private List<ReturnsRfbsGetV2ResponseRejectionReason> rejectionReason;

    /**
     * 返回货物的方法.
     *
     * 已废弃
     */
    @JsonProperty("return_method_description")
    private String returnMethodDescription;

    /**
     * 退款申请号码.
     */
    @JsonProperty("return_number")
    private String returnNumber;

    @JsonProperty("return_reason")
    private ReturnsRfbsGetV2ResponseReturnReason returnReason;

    /**
     * 邮件发送的踪号.
     */
    @JsonProperty("ru_post_tracking_number")
    private String ruPostTrackingNumber;

    @JsonProperty("state")
    private V2ReturnsRfbsGetV2ResponseState state;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
