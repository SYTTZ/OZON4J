package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着增长的{@code ASC} ; - 随着减少的{@code DESC}.
 */
public enum Postingv4PostingFbsUnfulfilledListRequestSortDirEnum {

    ASC("ASC"),
    DESC("DESC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Postingv4PostingFbsUnfulfilledListRequestSortDirEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Postingv4PostingFbsUnfulfilledListRequestSortDirEnum fromValue(String value) {
        for (Postingv4PostingFbsUnfulfilledListRequestSortDirEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
