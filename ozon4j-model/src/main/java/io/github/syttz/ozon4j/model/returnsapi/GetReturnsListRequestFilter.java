package io.github.syttz.ozon4j.model.returnsapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 过器. 只有一个过器在查询中使用:{@code logistic_return_date},{@code storage_tariffication_start_date}或{@code visual_status_change_moment},否则会带来错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetReturnsListRequestFilter {

    @JsonProperty("logistic_return_date")
    private V1TimeRangereturndate logisticReturnDate;

    @JsonProperty("storage_tariffication_start_date")
    private V1TimeRangestoragetariffication storageTarifficationStartDate;

    @JsonProperty("visual_status_change_moment")
    private V1TimeRangevisualstatus visualStatusChangeMoment;

    /**
     * 通过过器来查明订单的身份.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 通过发送号码来过.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;

    /**
     * 根据商品名称的过.
     */
    @JsonProperty("product_name")
    private String productName;

    /**
     * 通过商品的分类进行过.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 返回状态过器: - {@code DisputeOpened} 与买方开了争端; - {@code OnSellerApproval}  经销商同意; - {@code ArrivedAtReturnPlace} 在出售点; - {@code OnSellerClarification} 经销商澄清; - {@code OnSellerClarificationAfterPartialCompensation} 经销商部分补偿后澄清; - {@code OfferedPartialCompensation} 提出部分补偿; - {@code ReturnMoneyApproved} 批准退款; - {@code PartialCompensationReturned} 回归部分钱; - {@code CancelledDisputeNotOpen} 退款被拒绝,争端未公开; - {@code Rejected} 申请被拒绝; - {@code CrmRejected} 申请被拒绝; - {@code Cancelled} 申请被取消; - {@code Approved} 申请被卖家批准; - {@code ApprovedByOzon} 申请被 Ozon批准; - {@code ReceivedBySeller} 卖家收回; - {@code MovingToSeller} 返回卖家的路上; - {@code ReturningToSellerByCourier} 快递送回卖家; - {@code Utilizing} 被 утилиза; - {@code Utilized} 被废弃; - {@code MoneyReturned} 回归给买方; - {@code PartialCompensationInProcess} 被批准部分退款; - {@code DisputeYouOpened} 卖家开了争议; - {@code CompensationRejected} 被拒绝补偿; - {@code DisputeOpening} 已发送支持请求; - {@code CompensationOffered} 等待您的补偿决定; - {@code WaitingCompensation} 等待补偿; - {@code SendingError} 在发送支持请求时错误; - {@code CompensationRejectedBySla}  决策期限已过期; - {@code CompensationRejectedBySeller}  卖家拒绝补偿; - {@code MovingToOzon}
     */
    @JsonProperty("visual_status_name")
    private String visualStatusName;

    /**
     * 通过 [/v1/warehouse/list]#operation/WarehouseAPI_WarehouseList来获取.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 通过返回标签的行码来过.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 输送方案的过器:{@code FBS}或{@code FBO}.
     */
    @JsonProperty("return_schema")
    private String returnSchema;

    /**
     * 补偿状态的过器: - {@code 1} 发送; - {@code 2} 收到; - {@code 3} 取消; - {@code 4} 进行了解偿.
     */
    @JsonProperty("compensation_status_id")
    private Integer compensationStatusId;
}
