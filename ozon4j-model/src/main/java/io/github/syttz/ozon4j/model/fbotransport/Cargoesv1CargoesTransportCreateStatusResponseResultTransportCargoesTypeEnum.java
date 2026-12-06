package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交通货物座位类型:{@code PALLET} 托盘.
 */
public enum Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoesTypeEnum {

    PALLET("PALLET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoesTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoesTypeEnum fromValue(String value) {
        for (Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoesTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
