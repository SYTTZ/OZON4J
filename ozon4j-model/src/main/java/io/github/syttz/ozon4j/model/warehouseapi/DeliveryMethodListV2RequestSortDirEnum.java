package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着增长的{@code ASC} ; - 随着减少的{@code DESC}.
 */
public enum DeliveryMethodListV2RequestSortDirEnum {

    ASC("ASC"),
    DESC("DESC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryMethodListV2RequestSortDirEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryMethodListV2RequestSortDirEnum fromValue(String value) {
        for (DeliveryMethodListV2RequestSortDirEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
