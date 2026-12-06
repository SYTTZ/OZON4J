package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 部分类型: - {@code UNSPECIFIED} 未确定; - {@code OZON}  Ozon; - {@code SELLER} 卖家.
 */
public enum PickedSegmentSegmentTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    OZON("OZON"),
    SELLER("SELLER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    PickedSegmentSegmentTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PickedSegmentSegmentTypeEnum fromValue(String value) {
        for (PickedSegmentSegmentTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
