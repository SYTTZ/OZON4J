package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SellerOzonLogisticsInfoResponseAvailableSchemasEnum {

    UNKNOWN("UNKNOWN"),
    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerOzonLogisticsInfoResponseAvailableSchemasEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerOzonLogisticsInfoResponseAvailableSchemasEnum fromValue(String value) {
        for (SellerOzonLogisticsInfoResponseAvailableSchemasEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
