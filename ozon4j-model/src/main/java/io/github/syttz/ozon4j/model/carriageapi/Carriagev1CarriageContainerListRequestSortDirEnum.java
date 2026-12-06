package io.github.syttz.ozon4j.model.carriageapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着增长的{@code ASC} ; - 随着减少的{@code DESC}.
 */
public enum Carriagev1CarriageContainerListRequestSortDirEnum {

    ASC("ASC"),
    DESC("DESC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Carriagev1CarriageContainerListRequestSortDirEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Carriagev1CarriageContainerListRequestSortDirEnum fromValue(String value) {
        for (Carriagev1CarriageContainerListRequestSortDirEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
