package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着增长的{@code ASC} ; - 随着减少的{@code DESC}.
 */
public enum Postingv3PostingFboListRequestSortDirEnum {

    ASC("ASC"),
    DESC("DESC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Postingv3PostingFboListRequestSortDirEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Postingv3PostingFboListRequestSortDirEnum fromValue(String value) {
        for (Postingv3PostingFboListRequestSortDirEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
