package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 位置区的类型: - {@code UNSPECIFIED}  不需要按位置区分配; - {@code UNDEFINED}  不确定; - {@code SINGLE}  货物位置组成的位置区相同; - {@code MULTI}  货物位置组成的位置区不同.
 */
public enum Cargoesv2CargoesGetResponseSuppliesCargoesPlacementZoneTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    UNDEFINED("UNDEFINED"),
    TYPE_SINGLE("TYPE_SINGLE"),
    MULTI("MULTI");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesGetResponseSuppliesCargoesPlacementZoneTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesGetResponseSuppliesCargoesPlacementZoneTypeEnum fromValue(String value) {
        for (Cargoesv2CargoesGetResponseSuppliesCargoesPlacementZoneTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
