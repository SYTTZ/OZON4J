package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 产品未经检查的特征. 可能的限制: - {@code UNSPECIFIED} 未确定; - {@code LENGTH} 长度, - {@code WIDTH} 纬度, - {@code HEIGHT} 高度, - {@code WEIGHT} 重量, - {@code SUM_OF_DIMENSIONS} 测量量量, - {@code VOLUME_WEIGHT} 量量, - {@code VOLUME} 量, - {@code PRICE} 价格, - {@code LONGEST_SIDE} 最长的侧面.
 */
public enum ValidationErrorCharacteristicEnum {

    UNSPECIFIED("UNSPECIFIED"),
    LENGTH("LENGTH"),
    WIDTH("WIDTH"),
    HEIGHT("HEIGHT"),
    WEIGHT("WEIGHT"),
    SUM_OF_DIMENSIONS("SUM_OF_DIMENSIONS"),
    VOLUME_WEIGHT("VOLUME_WEIGHT"),
    VOLUME("VOLUME"),
    PRICE("PRICE"),
    LONGEST_SIDE("LONGEST_SIDE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ValidationErrorCharacteristicEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ValidationErrorCharacteristicEnum fromValue(String value) {
        for (ValidationErrorCharacteristicEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
