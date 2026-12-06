package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2ReportReturnsCreateRequestFilter {

    /**
     * 按工作方案的过器: - {@code FBS} 返回自己的仓库. - {@code FBO} 返回市场仓库. - {@code ALL} 所有返回.
     */
    @JsonProperty("delivery_schema")
    private V2ReportReturnsCreateRequestFilterDeliveryschema deliverySchema;

    /**
     * 报表显示的日期. 仅仅可用于过去三个月.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_from")
    private OffsetDateTime dateFrom;

    /**
     * 报表显示的日期. 仅仅可用于过去三个月.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_to")
    private OffsetDateTime dateTo;

    /**
     * 返回状态过器: - {@code DisputeOpened} 与买方开了争端; - {@code OnSellerApproval}  经销商同意; - {@code ArrivedAtReturnPlace} 在出售点; - {@code OnSellerClarification} 经销商澄清; - {@code OnSellerClarificationAfterPartialCompensation} 经销商部分补偿后澄清; - {@code OfferedPartialCompensation} 提出部分补偿; - {@code ReturnMoneyApproved} 批准退款; - {@code PartialCompensationReturned} 回归部分钱; - {@code CancelledDisputeNotOpen} 退款被拒绝,争端未公开; - {@code Rejected} 申请被拒绝; - {@code CrmRejected} 申请被拒绝; - {@code Cancelled} 申请被取消; - {@code Approved} 申请被卖家批准; - {@code ApprovedByOzon} 申请被Ozon批准; - {@code ReceivedBySeller} 卖家收到了退款; - {@code MovingToSeller} 返回到了卖家的路上; - {@code ReturnCompensated} 卖家收到了补偿; - {@code ReturningToSellerByCourier} 快递员将送回卖家; - {@code Utilizing} 被废弃; - {@code Utilized} 被废弃; - {@code MoneyReturned} 向买方返回全部; - {@code PartialCompensationInProcess} 被批准部分退款; - {@code DisputeYouOpened} 卖家开了争端; - {@code CompensationRejected} 拒绝赔偿; - {@code DisputeOpening} 已发送支持请求; - {@code CompensationOffered} 等待您的赔偿决定; - {@code WaitingCompensation}   期望赔偿; - {@code SendingError}   支持请求发送时错误; - {@code CompensationRejectedBySla}  期末已过期; - {@code CompensationRejectedBySeller}  卖家拒绝赔偿; - {@code MovingToOzon}   往Ozon仓库; - {@code ReturnedToOzon}  在Ozon仓库; - {@code MoneyReturnedBySystem}  快速回报; - {@code WaitingShipment}   期望发送.
     */
    @JsonProperty("status")
    private V2ReportReturnsCreateRequestFilterStatus status;
}
