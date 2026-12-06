package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 输送注册错误: - {@code ORDER_ERROR_TYPE_UNSPECIFIED} 未确定; - {@code INVALID_NUMBER_OF_PACKAGE_UNITS} 未表示在申请中错误的货物位数; - {@code MAXIMUM_NUMBER_OF_UNIQUE_SKU_REACHED} 已超过申请中唯一的 SKU 总数; - {@code MAXIMUM_BUNDLE_VOLUME_REACHED} 已达到最大的输送量; - {@code BUNDLE_ID_EMPTY} 未表示的输送组合; - {@code INVALID_SUPPLY_TYPE} 未表示或未表示的输送类型; - {@code INVALID_TIMESLOT} 未表示或未表示的时段; - {@code INVALID_WHC_NUMBER}  WHC的供应标识错误; - {@code DRAFT_LOCKED} 申请等待转移到订单中; - {@code DROP_OFF_POINTS_IS_EMPTY} 供应的下降没有显示出货地点; - {@code WAREHOUSE_IS_EMPTY} 没有显示仓库数据; - {@code BUSINESS_FLOW_TYPE_IS_EMPTY} 没有确定商务流程的类型; - {@code WAS_CANCELLED} 已经取消出货; - {@code PICK_UP_DETAILS_IS_EMPTY} 没有显示出出货货的数据; - 送货货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 送货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物: 货物
 */
public enum V1OrderErrorTypeEnum {

    ORDER_ERROR_TYPE_UNSPECIFIED("ORDER_ERROR_TYPE_UNSPECIFIED"),
    INVALID_NUMBER_OF_PACKAGE_UNITS("INVALID_NUMBER_OF_PACKAGE_UNITS"),
    MAXIMUM_NUMBER_OF_UNIQUE_SKU_REACHED("MAXIMUM_NUMBER_OF_UNIQUE_SKU_REACHED"),
    MAXIMUM_BUNDLE_VOLUME_REACHED("MAXIMUM_BUNDLE_VOLUME_REACHED"),
    BUNDLE_ID_EMPTY("BUNDLE_ID_EMPTY"),
    INVALID_SUPPLY_TYPE("INVALID_SUPPLY_TYPE"),
    INVALID_TIMESLOT("INVALID_TIMESLOT"),
    INVALID_WHC_NUMBER("INVALID_WHC_NUMBER"),
    DRAFT_LOCKED("DRAFT_LOCKED"),
    DROP_OFF_POINTS_IS_EMPTY("DROP_OFF_POINTS_IS_EMPTY"),
    WAREHOUSE_IS_EMPTY("WAREHOUSE_IS_EMPTY"),
    BUSINESS_FLOW_TYPE_IS_EMPTY("BUSINESS_FLOW_TYPE_IS_EMPTY"),
    WAS_CANCELLED("WAS_CANCELLED"),
    PICK_UP_DETAILS_IS_EMPTY("PICK_UP_DETAILS_IS_EMPTY"),
    INVALID_PICK_UP_DETAILS("INVALID_PICK_UP_DETAILS"),
    INVALID_PICK_UP_DATE("INVALID_PICK_UP_DATE"),
    INTERNAL_ERROR("INTERNAL_ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1OrderErrorTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1OrderErrorTypeEnum fromValue(String value) {
        for (V1OrderErrorTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
