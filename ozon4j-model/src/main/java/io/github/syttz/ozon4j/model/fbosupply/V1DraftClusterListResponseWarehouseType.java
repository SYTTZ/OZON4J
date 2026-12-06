package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 库类型: - {@code FULL_FILLMENT}
 */
public enum V1DraftClusterListResponseWarehouseType {

    FULL_FILLMENT("FULL_FILLMENT"),
    EXPRESS_DARK_STORE("EXPRESS_DARK_STORE"),
    SORTING_CENTER("SORTING_CENTER"),
    ORDERS_RECEIVING_POINT("ORDERS_RECEIVING_POINT"),
    CROSS_DOCK("CROSS_DOCK"),
    DISTRIBUTION_CENTER("DISTRIBUTION_CENTER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftClusterListResponseWarehouseType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftClusterListResponseWarehouseType fromValue(String value) {
        for (V1DraftClusterListResponseWarehouseType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
