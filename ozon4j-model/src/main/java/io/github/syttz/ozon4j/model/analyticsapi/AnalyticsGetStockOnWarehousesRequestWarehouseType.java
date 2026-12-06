package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 根据仓库类型的过器: - {@code EXPRESS_DARK_STORE}  Ozon 仓库带 Fresh. - {@code NOT_EXPRESS_DARK_STORE}  Ozon 仓库带 Fresh. - {@code ALL} 所有 Ozon 仓库.
 */
public enum AnalyticsGetStockOnWarehousesRequestWarehouseType {

    ALL("ALL"),
    EXPRESS_DARK_STORE("EXPRESS_DARK_STORE"),
    NOT_EXPRESS_DARK_STORE("NOT_EXPRESS_DARK_STORE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AnalyticsGetStockOnWarehousesRequestWarehouseType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AnalyticsGetStockOnWarehousesRequestWarehouseType fromValue(String value) {
        for (AnalyticsGetStockOnWarehousesRequestWarehouseType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
