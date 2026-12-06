package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 移除运输货物位置的类型: - {@code UNBIND_CONTAINED_CARGOES} 除了运输货物位置,并将所有货物位置从此解锁; - {@code DELETE_CONTAINED_CARGOES} 除了运输货物位置和货物位置.
 */
public enum Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum {

    UNBIND_CONTAINED_CARGOES("UNBIND_CONTAINED_CARGOES"),
    DELETE_CONTAINED_CARGOES("DELETE_CONTAINED_CARGOES");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum fromValue(String value) {
        for (Cargoesv2CargoesDeleteRequestTransportCargoDeletionTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
