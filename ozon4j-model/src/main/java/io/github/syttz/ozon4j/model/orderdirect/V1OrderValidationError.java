package io.github.syttz.ozon4j.model.orderdirect;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 错误信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1OrderValidationError {

    /**
     * 错误类型: - {@code ERROR_TYPE_UNSPECIFIED} 未确定; - {@code DELIVERY_DRIVER_NAME_LENGTH_MAXIMUM_REACHED} 超越驾驶员的自动驾驶信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息信息 - {@code DELIVERY_VEHICLE_REGISTRATION_PLATE_EMPTY} 车号不显示; - {@code DELIVERY_TPL_NAME_EMPTY} 外运输商名称不显示; - {@code DELIVERY_TRACKING_NUMBER_EMPTY}  轨迹号不显示; - {@code SUPPLY_TYPE_NOT_SUPPORTED}  供应类型不支持; - {@code INVALID_BUSINESS_FLOW}  错误的业务流; - {@code ORDER_LOCKED}  无法编辑商品组合; - {@code INVALID_TIMESLOT}  时段不显示或不显示; - {@code DROP_OFF_DETAILS_EMPTY}  点的落后细节不显示; - {@code PICK_UP_ADDRESS_IS_EMPTY} 接收点地址细节未显示; - {@code PICK_UP_SENDER_NAME_IS_EMPTY} 发送人的电话号码未显示; - {@code PICK_UP_SENDER_PHONE_IS_EMPTY} 发送人的电话号码未显示; - {@code PICK_UP_ADDRESS_IS_TOO_LARGE} 接收点地址长度超过; - {@code PICK_UP_SENDER_NAME_IS_TOO_LARGE} 发送人的电话号码长度超过; - {@code PICK_UP_SENDER_PHONE_IS_TOO_LARGE} 发送人的电话号码长度超过; - {@code PICK_UP_COMMENT_IS_TOO_LARGE} 发送的评论长度超过; - {@code PICK_UP_DETAILS_EMPTY}  没显示的接收点细节; - {@code DROP_OFF_ADDRESS_NOT_SET} 没有显示的点的下降地址; - {@code INVALID_STATE}  错误状态.
     *
     * 默认值：ERROR_TYPE_UNSPECIFIED
     */
    @JsonProperty("order_errors")
    private List<V1OrderValidationErrorErrorType> orderErrors;
}
