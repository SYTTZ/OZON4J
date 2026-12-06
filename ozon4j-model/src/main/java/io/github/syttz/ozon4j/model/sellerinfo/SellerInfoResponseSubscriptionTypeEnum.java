package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 订阅类型: - {@code UNKNOWN} 未知, - {@code UNSPECIFIED} 没有订阅, - {@code PREMIUM}  Premium, - {@code PREMIUM_LITE}  Premium Lite, - {@code PREMIUM_PLUS}  Premium Plus, - {@code PREMIUM_PRO}  Premium Pro.
 */
public enum SellerInfoResponseSubscriptionTypeEnum {

    UNKNOWN("UNKNOWN"),
    UNSPECIFIED("UNSPECIFIED"),
    PREMIUM("PREMIUM"),
    PREMIUM_LITE("PREMIUM_LITE"),
    PREMIUM_PLUS("PREMIUM_PLUS"),
    PREMIUM_PRO("PREMIUM_PRO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerInfoResponseSubscriptionTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerInfoResponseSubscriptionTypeEnum fromValue(String value) {
        for (SellerInfoResponseSubscriptionTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
