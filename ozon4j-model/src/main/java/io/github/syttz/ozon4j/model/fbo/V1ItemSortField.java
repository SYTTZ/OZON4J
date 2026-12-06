package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 按参数排序: - {@code SKU}  SKU; - {@code NAME} 商品名称; - {@code QUANTITY} 数量; - {@code TOTAL_VOLUME_IN_LITRES} 升量.
 */
public enum V1ItemSortField {

    SKU("SKU"),
    NAME("NAME"),
    QUANTITY("QUANTITY"),
    TOTAL_VOLUME_IN_LITRES("TOTAL_VOLUME_IN_LITRES");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ItemSortField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ItemSortField fromValue(String value) {
        for (V1ItemSortField candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
