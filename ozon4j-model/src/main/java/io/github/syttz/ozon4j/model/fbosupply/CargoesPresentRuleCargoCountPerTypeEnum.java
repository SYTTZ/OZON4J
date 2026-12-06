package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物位置类型: - {@code BOX} 盒子, - {@code PALLET} 托盘.
 */
public enum CargoesPresentRuleCargoCountPerTypeEnum {

    BOX("BOX"),
    PALLET("PALLET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CargoesPresentRuleCargoCountPerTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CargoesPresentRuleCargoCountPerTypeEnum fromValue(String value) {
        for (CargoesPresentRuleCargoCountPerTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
