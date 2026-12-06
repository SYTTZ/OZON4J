package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付类型: - {@code CREATE_TYPE_CROSSDOCK} 跨道кинг, - {@code CREATE_TYPE_DIRECT} 直线.
 */
public enum V1CreateType {

    CREATE_TYPE_CROSSDOCK("CREATE_TYPE_CROSSDOCK"),
    CREATE_TYPE_DIRECT("CREATE_TYPE_DIRECT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CreateType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CreateType fromValue(String value) {
        for (V1CreateType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
