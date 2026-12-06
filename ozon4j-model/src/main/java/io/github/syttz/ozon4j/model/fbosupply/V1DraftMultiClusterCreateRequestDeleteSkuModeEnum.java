package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 清除未经交付的 SKU 模式. 可能的含义: - {@code PARTIAL} 系统只会删除未经检查的 SKU 单位; - {@code FULL} 系统将删除所有 SKU 单位,如果至少有一个 SKU 单位未经检查.
 */
public enum V1DraftMultiClusterCreateRequestDeleteSkuModeEnum {

    FULL("FULL"),
    PARTIAL("PARTIAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftMultiClusterCreateRequestDeleteSkuModeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftMultiClusterCreateRequestDeleteSkuModeEnum fromValue(String value) {
        for (V1DraftMultiClusterCreateRequestDeleteSkuModeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
