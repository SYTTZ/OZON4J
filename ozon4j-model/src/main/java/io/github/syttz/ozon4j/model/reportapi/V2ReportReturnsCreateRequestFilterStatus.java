package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回状态过器: - {@code DisputeOpened} 与买方开了争端; - {@code OnSellerApproval}  经销商同意; - {@code ArrivedAtReturnPlace} 在出售点; - {@code OnSellerClarification} 经销商澄清; - {@code OnSellerClarificationAfterPartialCompensation} 经销商部分补偿后澄清; - {@code OfferedPartialCompensation} 提出部分补偿; - {@code ReturnMoneyApproved} 批准退款; - {@code PartialCompensationReturned} 回归部分钱; - {@code CancelledDisputeNotOpen} 退款被拒绝,争端未公开; - {@code Rejected} 申请被拒绝; - {@code CrmRejected} 申请被拒绝; - {@code Cancelled} 申请被取消; - {@code Approved} 申请被卖家批准; - {@code ApprovedByOzon} 申请被Ozon批准; - {@code ReceivedBySeller} 卖家收到了退款; - {@code MovingToSeller} 返回到了卖家的路上; - {@code ReturnCompensated} 卖家收到了补偿; - {@code ReturningToSellerByCourier} 快递员将送回卖家; - {@code Utilizing} 被废弃; - {@code Utilized} 被废弃; - {@code MoneyReturned} 向买方返回全部; - {@code PartialCompensationInProcess} 被批准部分退款; - {@code DisputeYouOpened} 卖家开了争端; - {@code CompensationRejected} 拒绝赔偿; - {@code DisputeOpening} 已发送支持请求; - {@code CompensationOffered} 等待您的赔偿决定; - {@code WaitingCompensation}   期望赔偿; - {@code SendingError}   支持请求发送时错误; - {@code CompensationRejectedBySla}  期末已过期; - {@code CompensationRejectedBySeller}  卖家拒绝赔偿; - {@code MovingToOzon}   往Ozon仓库; - {@code ReturnedToOzon}  在Ozon仓库; - {@code MoneyReturnedBySystem}  快速回报; - {@code WaitingShipment}   期望发送.
 */
public enum V2ReportReturnsCreateRequestFilterStatus {

    DisputeOpened("DisputeOpened"),
    OnSellerApproval("OnSellerApproval"),
    ArrivedAtReturnPlace("ArrivedAtReturnPlace"),
    OnSellerClarification("OnSellerClarification"),
    OnSellerClarificationAfterPartialCompensation("OnSellerClarificationAfterPartialCompensation"),
    OfferedPartialCompensation("OfferedPartialCompensation"),
    ReturnMoneyApproved("ReturnMoneyApproved"),
    PartialCompensationReturned("PartialCompensationReturned"),
    CancelledDisputeNotOpen("CancelledDisputeNotOpen"),
    Rejected("Rejected"),
    CrmRejected("CrmRejected"),
    Cancelled("Cancelled"),
    Approved("Approved"),
    ApprovedByOzon("ApprovedByOzon"),
    ReceivedBySeller("ReceivedBySeller"),
    MovingToSeller("MovingToSeller"),
    ReturnCompensated("ReturnCompensated"),
    ReturningToSellerByCourier("ReturningToSellerByCourier"),
    Utilizing("Utilizing"),
    Utilized("Utilized"),
    MoneyReturned("MoneyReturned"),
    PartialCompensationInProcess("PartialCompensationInProcess"),
    DisputeYouOpened("DisputeYouOpened"),
    CompensationRejected("CompensationRejected"),
    DisputeOpening("DisputeOpening"),
    CompensationOffered("CompensationOffered"),
    WaitingCompensation("WaitingCompensation"),
    SendingError("SendingError"),
    CompensationRejectedBySla("CompensationRejectedBySla"),
    CompensationRejectedBySeller("CompensationRejectedBySeller"),
    MovingToOzon("MovingToOzon"),
    ReturnedToOzon("ReturnedToOzon"),
    MoneyReturnedBySystem("MoneyReturnedBySystem"),
    WaitingShipment("WaitingShipment");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2ReportReturnsCreateRequestFilterStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2ReportReturnsCreateRequestFilterStatus fromValue(String value) {
        for (V2ReportReturnsCreateRequestFilterStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
