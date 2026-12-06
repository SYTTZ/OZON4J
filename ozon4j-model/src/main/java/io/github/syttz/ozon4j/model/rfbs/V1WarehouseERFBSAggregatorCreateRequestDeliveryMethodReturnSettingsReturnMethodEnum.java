package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回方式: - {@code UNSPECIFIED} 未确定, - {@code COURIER} 由快递商, - {@code TRANSPORT_COMPANY} 由交通公司.
 */
public enum V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum {

    UNSPECIFIED("UNSPECIFIED"),
    COURIER("COURIER"),
    TRANSPORT_COMPANY("TRANSPORT_COMPANY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum fromValue(String value) {
        for (V1WarehouseERFBSAggregatorCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
