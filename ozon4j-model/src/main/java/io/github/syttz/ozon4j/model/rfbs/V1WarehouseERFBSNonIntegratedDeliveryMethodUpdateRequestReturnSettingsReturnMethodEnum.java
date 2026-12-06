package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回方式: - 快递器:{@code COURIER}; - 交通公司:{@code TRANSPORT_COMPANY}.
 */
public enum V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettingsReturnMethodEnum {

    COURIER("COURIER"),
    TRANSPORT_COMPANY("TRANSPORT_COMPANY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettingsReturnMethodEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettingsReturnMethodEnum fromValue(String value) {
        for (V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestReturnSettingsReturnMethodEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
