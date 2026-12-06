package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 可能的错误: - {@code UNSPECIFIED} 错误未确定; - {@code EMPTY_ITEMS_LIST} 已传输了空白的 {@code items}列表; - {@code ITEMS_COUNT_MORE_THAN_MAX} 超过了 {@code sku}数量; - {@code UNKNOWN_CLUSTER_IDS} 没有这样的 {@code id}的集群; - {@code ITEMS_VALIDATION} 商品组合验证错误; - {@code DROP_OFF_POINT_DOES_NOT_EXIST} 没有这样的 {@code id}的发货地点; - {@code DROP_OFF_POINT_HAS_NO_TIMESLOTS} 没有可用的发货地点; - {@code TOTAL_VOLUME_IN_LITRES_INVALID} 供应的商品量太大,这点不适合. - {@code SKU_DISTRIBUTION_REQUIRED_BUT_NOT_POSSIBLE} 需要分发 SKU,但不可能. - {@code CROSS_DOCK_IN_DELIVERY_POINT_DISABLED_FOR_SELLER} 通过订单点通过跨码递交无法供应. - {@code DUPLICATE_SKUS_IN_REQUEST} 在请求中有 SKU 副本. - {@code CAN_NOT_CREATE_DRAFT} 未能创建图案. - {@code DRAFT_TOTALS_INVALID_ERROR} 图案中错误的结尾数据. - {@code CAN_NOT_START_CALCULATION}  无法开始计算; - {@code PICKUP_IS_NOT_AVAILABLE} 自出货不可; - {@code DROP_OFF_NOT_COMPATIBLE_WITH_PICKUP} 出货地点与自出货不可相符; - {@code LIMIT_EXCEEDED_ACCORDING_TO_SHIPMENT_DISCIPLINE} 由于评级差,商品组合超过限制; - {@code BACKUP_SUPPLY_ALREADY_USED} 由于评级差,集群不可,备用供应已经使用. - {@code UNDEFINED} 未知错误.
 */
public enum ErrorErrorMessageEnum {

    UNSPECIFIED("UNSPECIFIED"),
    EMPTY_ITEMS_LIST("EMPTY_ITEMS_LIST"),
    ITEMS_COUNT_MORE_THAN_MAX("ITEMS_COUNT_MORE_THAN_MAX"),
    UNKNOWN_CLUSTER_IDS("UNKNOWN_CLUSTER_IDS"),
    ITEMS_VALIDATION("ITEMS_VALIDATION"),
    DROP_OFF_POINT_DOES_NOT_EXIST("DROP_OFF_POINT_DOES_NOT_EXIST"),
    DROP_OFF_POINT_HAS_NO_TIMESLOTS("DROP_OFF_POINT_HAS_NO_TIMESLOTS"),
    TOTAL_VOLUME_IN_LITRES_INVALID("TOTAL_VOLUME_IN_LITRES_INVALID"),
    SKU_DISTRIBUTION_REQUIRED_BUT_NOT_POSSIBLE("SKU_DISTRIBUTION_REQUIRED_BUT_NOT_POSSIBLE"),
    CROSS_DOCK_IN_DELIVERY_POINT_DISABLED_FOR_SELLER("CROSS_DOCK_IN_DELIVERY_POINT_DISABLED_FOR_SELLER"),
    DUPLICATE_SKUS_IN_REQUEST("DUPLICATE_SKUS_IN_REQUEST"),
    CAN_NOT_CREATE_DRAFT("CAN_NOT_CREATE_DRAFT"),
    DRAFT_TOTALS_INVALID_ERROR("DRAFT_TOTALS_INVALID_ERROR"),
    CAN_NOT_START_CALCULATION("CAN_NOT_START_CALCULATION"),
    PICKUP_IS_NOT_AVAILABLE("PICKUP_IS_NOT_AVAILABLE"),
    DROP_OFF_NOT_COMPATIBLE_WITH_PICKUP("DROP_OFF_NOT_COMPATIBLE_WITH_PICKUP"),
    LIMIT_EXCEEDED_ACCORDING_TO_SHIPMENT_DISCIPLINE("LIMIT_EXCEEDED_ACCORDING_TO_SHIPMENT_DISCIPLINE"),
    BACKUP_SUPPLY_ALREADY_USED("BACKUP_SUPPLY_ALREADY_USED"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ErrorErrorMessageEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ErrorErrorMessageEnum fromValue(String value) {
        for (ErrorErrorMessageEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
