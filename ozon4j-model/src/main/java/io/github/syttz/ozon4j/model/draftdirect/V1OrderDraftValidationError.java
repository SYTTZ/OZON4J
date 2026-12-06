package io.github.syttz.ozon4j.model.draftdirect;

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
public class V1OrderDraftValidationError {

    /**
     * 错误类型: - {@code ERROR_TYPE_UNSPECIFIED} 未确定; - {@code ORDER_DRAFT_LOCKED} 图案被封锁; - {@code DELIVERY_DRIVER_NAME_LENGTH_MAXIMUM_REACHED} 超过驾驶员名称的长度; - {@code DELIVERY_VEHICLE_GENRE_LENGTH_MAXIMUM_REACHED} 超过汽车类型的长度; - {@code DELIVERY_VEHICLE_REGISTRATION_PLATE_LENGTH_MAXIMUM_REACHED} 超过汽车号码的长度; - {@code DELIVERY_TPL_NAME_LENGTH_MAXIMUM_REACHED} 超过外运输商名称的长度; - {@code DELIVERY_TRACKING_NUMBER_LENGTH_MAXIMUM_REACHED} 超过跟踪号码的长度; - {@code DELIVERY_DRIVER_NAME_EMPTY}  驾驶员的FIO未显示; - {@code DELIVERY_VEHICLE_GENRE_EMPTY} 车型未显示; - {@code DELIVERY_VEHICLE_REGISTRATION_PLATE_EMPTY} 车号未显示; - {@code DELIVERY_TPL_NAME_EMPTY} 外运输商名称未显示; - {@code DELIVERY_TRACKING_NUMBER_EMPTY} 轨道号未显示; - {@code INVALID_BUSINESS_FLOW} 错误的业务流; - {@code SUPPLY_TYPE_NOT_SUPPORTED} 供应类型未支持; - {@code INVALID_STATE} 错误状态.
     *
     * 默认值：ERROR_TYPE_UNSPECIFIED
     */
    @JsonProperty("errors")
    private List<V1OrderDraftValidationErrorErrorType> errors;
}
