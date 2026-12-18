package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Страна витрины
 */
public enum CamptypeMarketplaceID {

    MARKETPLACE_ID_RU("MARKETPLACE_ID_RU"),
    MARKETPLACE_ID_KZ("MARKETPLACE_ID_KZ"),
    MARKETPLACE_ID_BY("MARKETPLACE_ID_BY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CamptypeMarketplaceID(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CamptypeMarketplaceID fromValue(String value) {
        for (CamptypeMarketplaceID candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
