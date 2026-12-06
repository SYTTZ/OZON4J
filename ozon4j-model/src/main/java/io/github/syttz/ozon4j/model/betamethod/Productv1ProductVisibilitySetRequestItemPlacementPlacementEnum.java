package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物发布平台: - {@code OZON} 仅在Ozon上. - {@code SELECT} 仅在Ozon上. &amp;lt;br&amp;gt; [详细关于Ozon 在卖家知识库]
 */
public enum Productv1ProductVisibilitySetRequestItemPlacementPlacementEnum {

    OZON("OZON"),
    SELECT("SELECT"),
    OZON_SELECT("OZON_SELECT"),
    NONE("NONE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv1ProductVisibilitySetRequestItemPlacementPlacementEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv1ProductVisibilitySetRequestItemPlacementPlacementEnum fromValue(String value) {
        for (Productv1ProductVisibilitySetRequestItemPlacementPlacementEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
