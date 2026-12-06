package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V2DraftSupplyCreateStatusResponse {

    /**
     * 错误的原因: - {@code UNSPECIFIED} 未确定; - {@code SOME_SERVICE_ERROR}  输送编辑时的错误; - {@code ORDER_SKU_LIMIT}  输送中的货物数量超过5000; - {@code INVALID_QUANTITY_OR_QUANT} 货物数量或货物位置不正确; - {@code ORDER_ALREADY_CREATED} 订单已经创建; - {@code ORDER_CREATION_IN_PROGRESS}  创建过程中订单; - {@code DRAFT_DOES_NOT_EXIST} 图案不存在; - {@code CONTRACTOR_CAN_NOT_CREATE_ORDER}  合伙人无法创建订单; - {@code INACTIVE_CONTRACT} 不能编辑不活跃的合同的供应组合; - {@code DRAFT_INCORRECT_STATE} 不正确的图案状态; - {@code INVALID_VOLUME} 不正确的供应量; - {@code INVALID_ROUTE} 不正确的路线; - {@code INVALID_STORAGE_WAREHOUSE} 不正确的存储库; - {@code INVALID_STORAGE_REGION} 不正确的存储区域; - {@code INVALID_SPLITTING} 不正确的分类; - {@code INVALID_SUPPLY_CONTENT} 不正确的供应内容; - {@code TIMESLOT_NOT_AVAILABLE} 没有可用时机; - {@code SKU_DISTRIBUTION_REQUIRED_BUT_NOT_POSSIBLE} 需要分发 SKU,但不可能; - {@code XDOCK_IN_DELIVERY_POINT_DISABLED_FOR_SELLER} 通过订单点通过跨码交付无法供应; - {@code DRAFT_IS_LOCKED} 图案被封锁; - {@code INVALID_PACKAGE_UNITS_COUNTS} 货物容量不准确; - {@code SELLER_CONVERSATION_DOES_NOT_EXIST} 这样的 {@code id} 运输点不存在; - {@code USER_CAN_NOT_CREATE_SELLER_CONVERSATION} 用户不能给卖家写信; - {@code SKU_WITH_ETTN_REQUIRED_TAG_NOT_ALLOWED_FOR_DROP_OFF_POINT} 标记着{@code is_ettn_required}的商品未被允许出货; - {@code INVALID_SELLER_WAREHOUSE} 卖家的仓库无法获得; - {@code PICKUP_ORDER_LIMIT_EXCEEDED} 超出自带订单的限额; - {@code MINIMUM_VOLUME_IN_LITRES_INVALID} 不准确的最低量升; - {@code INVALID_CLUSTERS_COUNT} 并非所有集群都从计算中转移; - {@code UNDEFINED} 未知错误.
     */
    @JsonProperty("error_reasons")
    private List<V2DraftSupplyCreateStatusResponseErrorReasonEnum> errorReasons;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    @JsonProperty("status")
    private V2DraftSupplyCreateStatusResponseStatusEnum status;
}
