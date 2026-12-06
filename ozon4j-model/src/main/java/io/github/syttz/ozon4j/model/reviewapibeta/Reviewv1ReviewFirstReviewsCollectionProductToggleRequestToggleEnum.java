package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 收集反的行动: - {@code ON} 继续收集反; - {@code OFF} 停止收集反.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum {

    ON("ON"),
    OFF("OFF");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductToggleRequestToggleEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
