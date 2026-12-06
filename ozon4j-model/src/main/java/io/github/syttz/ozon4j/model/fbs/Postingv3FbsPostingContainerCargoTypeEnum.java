package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物位置类型: - {@code BOX} 盒; - {@code PALLET} 托盘.
 */
public enum Postingv3FbsPostingContainerCargoTypeEnum {

    BOX("BOX"),
    PALLET("PALLET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Postingv3FbsPostingContainerCargoTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Postingv3FbsPostingContainerCargoTypeEnum fromValue(String value) {
        for (Postingv3FbsPostingContainerCargoTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
