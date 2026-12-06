package io.github.syttz.ozon4j.model.questionsanswers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着减少的{@code DESC} ; - 随着增长的{@code ASC}.
 */
public enum Questionv1GetQuestionListRequestSortDirEnum {

    DESC("DESC"),
    ASC("ASC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Questionv1GetQuestionListRequestSortDirEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Questionv1GetQuestionListRequestSortDirEnum fromValue(String value) {
        for (Questionv1GetQuestionListRequestSortDirEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
