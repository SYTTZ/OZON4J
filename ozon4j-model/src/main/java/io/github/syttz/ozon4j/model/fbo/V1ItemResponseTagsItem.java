package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1ItemResponseTagsItem {

    EVSD_REQUIRED("EVSD_REQUIRED"),
    MARKING_REQUIRED("MARKING_REQUIRED"),
    MARKING_POSSIBLE("MARKING_POSSIBLE"),
    JEWELRY("JEWELRY"),
    TRACEABLE("TRACEABLE"),
    ETTN_REQUIRED("ETTN_REQUIRED"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ItemResponseTagsItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ItemResponseTagsItem fromValue(String value) {
        for (V1ItemResponseTagsItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
