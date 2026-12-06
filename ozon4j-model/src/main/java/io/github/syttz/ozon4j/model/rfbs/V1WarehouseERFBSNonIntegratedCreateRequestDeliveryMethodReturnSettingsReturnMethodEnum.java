package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回方式: - 运送{@code COURIER}, - 运输公司.
 */
public enum V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum {

    COURIER("COURIER"),
    TRANSPORT_COMPANY("TRANSPORT_COMPANY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum fromValue(String value) {
        for (V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodReturnSettingsReturnMethodEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
