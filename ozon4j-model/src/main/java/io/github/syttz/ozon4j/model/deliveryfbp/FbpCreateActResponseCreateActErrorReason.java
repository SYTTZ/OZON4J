package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum FbpCreateActResponseCreateActErrorReason {

    CREATE_ACT_ERROR_REASON_UNSPECIFIED("CREATE_ACT_ERROR_REASON_UNSPECIFIED"),
    INVALID_ORDER_TYPE("INVALID_ORDER_TYPE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FbpCreateActResponseCreateActErrorReason(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FbpCreateActResponseCreateActErrorReason fromValue(String value) {
        for (FbpCreateActResponseCreateActErrorReason candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
