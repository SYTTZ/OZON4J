package io.github.syttz.ozon4j.model.returnapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回类型: - {@code UNSPECIFIED} 未显示; - {@code EXEMPLAR} 商品副本; - {@code POSTING} 发货; - {@code TRANSIT_BOX} 通行盒.
 */
public enum Returnv1GiveoutInfoResponseArticleDetailsTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    EXEMPLAR("EXEMPLAR"),
    POSTING("POSTING"),
    TRANSIT_BOX("TRANSIT_BOX");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1GiveoutInfoResponseArticleDetailsTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1GiveoutInfoResponseArticleDetailsTypeEnum fromValue(String value) {
        for (Returnv1GiveoutInfoResponseArticleDetailsTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
