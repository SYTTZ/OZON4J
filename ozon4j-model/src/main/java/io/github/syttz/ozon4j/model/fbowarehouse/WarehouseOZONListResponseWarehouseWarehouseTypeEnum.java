package io.github.syttz.ozon4j.model.fbowarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 库类型: - {@code UNSPECIFIED} 未显示; - {@code FULL_FILLMENT}   完整片; - {@code FULL_FILLMENT_RETURNS}  返回库; - {@code FULL_FILLMENT_DEFECT}  结婚库; - {@code EXPRESS_DARK_STORE}  鲜货库; - {@code CROSS_DOCK}  跨道库; - {@code SORTING_CENTER}  分类中心; - {@code PHARMACY}  药房库; - {@code DISTRIBUTION_CENTER}  分类中心; - {@code ORDERS_RECEIVING_POINT}  订单接收点; - {@code OUTSOURCE_FF}   ау特сорс-库; - {@code B2B}  B2B-库; 现在,我们要做什么?
 */
public enum WarehouseOZONListResponseWarehouseWarehouseTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    FULL_FILLMENT("FULL_FILLMENT"),
    FULL_FILLMENT_RETURNS("FULL_FILLMENT_RETURNS"),
    FULL_FILLMENT_DEFECT("FULL_FILLMENT_DEFECT"),
    EXPRESS_DARK_STORE("EXPRESS_DARK_STORE"),
    CROSS_DOCK("CROSS_DOCK"),
    SORTING_CENTER("SORTING_CENTER"),
    PHARMACY("PHARMACY"),
    DISTRIBUTION_CENTER("DISTRIBUTION_CENTER"),
    ORDERS_RECEIVING_POINT("ORDERS_RECEIVING_POINT"),
    OUTSOURCE_FF("OUTSOURCE_FF"),
    B2B("B2B"),
    EXTERNAL_FF("EXTERNAL_FF");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    WarehouseOZONListResponseWarehouseWarehouseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static WarehouseOZONListResponseWarehouseWarehouseTypeEnum fromValue(String value) {
        for (WarehouseOZONListResponseWarehouseWarehouseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
