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
public class Fbpv1OrderValidationError {

    /**
     * 错误类型: - {@code DELIVERY_DRIVER_NAME_LENGTH_MAXIMUM_REACHED} 超越驾驶员的FIO长度; - {@code DELIVERY_VEHICLE_GENRE_LENGTH_MAXIMUM_REACHED} 超越汽车类型的长度; - {@code DELIVERY_VEHICLE_REGISTRATION_PLATE_LENGTH_MAXIMUM_REACHED} 超越汽车号码的长度; - {@code DELIVERY_TPL_NAME_LENGTH_MAXIMUM_REACHED} 超越第三方交通公司名称的长度; - {@code DELIVERY_TRACKING_NUMBER_LENGTH_MAXIMUM_REACHED} 超越轨道号码的长度; - {@code DELIVERY_DRIVER_NAME_EMPTY}  没有显示驾驶员的FIO; - {@code DELIVERY_VEHICLE_GENRE_EMPTY} 车型未显示; - {@code DELIVERY_VEHICLE_REGISTRATION_PLATE_EMPTY}  没有显示汽车号码; - {@code DELIVERY_TPL_NAME_EMPTY} 第三方运输公司名称未指; - {@code DELIVERY_TRACKING_NUMBER_EMPTY}  轨迹号码未指; - {@code DELIVERY_BY_SELLER_EMPTY}  卖家未指; - {@code DELIVERY_BY_TPL_EMPTY} 第三方运输公司未指; - {@code RECEIVE_DATE_NOT_SET}  获取日期未指; - {@code SUPPLY_TYPE_NOT_SUPPORTED}   供应类型未支持; - {@code INVALID_BUSINESS_FLOW}  错误的业务流; - {@code ORDER_LOCKED} 不能编辑商品组合; - {@code INVALID_TIMESLOT} 时段不当; - {@code DROP_OFF_DETAILS_EMPTY} 点的落后细节不显示; - {@code PICK_UP_ADDRESS_IS_EMPTY} 点的取取地址不显示; - {@code PICK_UP_SENDER_NAME_IS_EMPTY} 发送人的个人资料不显示; - {@code PICK_UP_SENDER_PHONE_IS_EMPTY} 发送人的电话号码不显示; - {@code PICK_UP_ADDRESS_IS_TOO_LARGE} 点的取地址长度超过; - {@code PICK_UP_SENDER_NAME_IS_TOO_LARGE} 点的取地址长度超过; - {@code PICK_UP_SENDER_PHONE_IS_TOO_LARGE} 超过发送者的电话号码的长度; - {@code PICK_UP_COMMENT_IS_TOO_LARGE} 超过了送货评论的长度; - {@code PICK_UP_DETAILS_EMPTY} 没有显示点的取取点细节; - {@code DROP_OFF_ADDRESS_NOT_SET} 没有显示点的离线地址; - {@code INVALID_DECLINE_REASON_FOR_WAREHOUSE_TYPE} 取消的原因不适合仓库类型; - {@code PICK_UP_SENDER_PHONE_HAS_NOT_ALLOWED_CHARS} 发送者的电话号码中的禁止符号; - {@code TIMESLOT_EMPTY} 没有显示时段; - {@code TIMESLOT_EXPIRED}  交付未到指定时段; - {@code BUNDLE_UPDATE_ALREADY_IN_PROGRESS}  已启动了交付信息更新; - {@code INVALID_STATE}  状态错误.
     */
    @JsonProperty("order_errors")
    private List<Fbpv1OrderValidationErrorErrorType> orderErrors;
}
