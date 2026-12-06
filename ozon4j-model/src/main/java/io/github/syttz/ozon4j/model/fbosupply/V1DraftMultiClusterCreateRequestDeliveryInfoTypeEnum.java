package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付类型: - {@code DROPOFF} 到达点的关; - {@code PICKUP} 从卖家仓库通过快递送货.
 */
public enum V1DraftMultiClusterCreateRequestDeliveryInfoTypeEnum {

    DROPOFF("DROPOFF"),
    PICKUP("PICKUP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftMultiClusterCreateRequestDeliveryInfoTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftMultiClusterCreateRequestDeliveryInfoTypeEnum fromValue(String value) {
        for (V1DraftMultiClusterCreateRequestDeliveryInfoTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
