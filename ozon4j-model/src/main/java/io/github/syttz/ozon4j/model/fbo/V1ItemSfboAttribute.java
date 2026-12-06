package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 超级货物的标签: - {@code ITEM_SFBO_ATTRIBUTE_NONE} 没有标签; - {@code ITEM_SFBO_ATTRIBUTE_SUPER_FBO} 超级货物; - {@code ITEM_SFBO_ATTRIBUTE_ANTI_FBO} 不用品.
 */
public enum V1ItemSfboAttribute {

    ITEM_SFBO_ATTRIBUTE_NONE("ITEM_SFBO_ATTRIBUTE_NONE"),
    ITEM_SFBO_ATTRIBUTE_SUPER_FBO("ITEM_SFBO_ATTRIBUTE_SUPER_FBO"),
    ITEM_SFBO_ATTRIBUTE_ANTI_FBO("ITEM_SFBO_ATTRIBUTE_ANTI_FBO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ItemSfboAttribute(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ItemSfboAttribute fromValue(String value) {
        for (V1ItemSfboAttribute candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
