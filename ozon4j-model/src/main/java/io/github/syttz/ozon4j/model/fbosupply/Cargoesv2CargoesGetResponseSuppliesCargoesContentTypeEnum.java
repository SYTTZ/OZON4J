package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物位置的类型: - {@code UNSPECIFIED} 未确定; - {@code MONO} 单机或单机盒; - {@code MIX} 单机或单机 没有.
 */
public enum Cargoesv2CargoesGetResponseSuppliesCargoesContentTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    MONO("MONO"),
    MIX("MIX"),
    NONE("NONE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesGetResponseSuppliesCargoesContentTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesGetResponseSuppliesCargoesContentTypeEnum fromValue(String value) {
        for (Cargoesv2CargoesGetResponseSuppliesCargoesContentTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
