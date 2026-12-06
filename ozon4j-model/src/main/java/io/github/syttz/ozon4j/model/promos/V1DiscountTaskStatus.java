package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 优惠申请状态: - {@code NEW} 新, - {@code SEEN} 查看, - {@code APPROVED} 批准, - {@code PARTLY_APPROVED} 部分批准, - {@code DECLINED} 拒绝, - {@code AUTO_DECLINED} 被自动拒绝, - {@code DECLINED_BY_USER} 被买方拒绝, - {@code COUPON} 折扣, - {@code PURCHASED} 购买.
 */
public enum V1DiscountTaskStatus {

    NEW("NEW"),
    SEEN("SEEN"),
    APPROVED("APPROVED"),
    PARTLY_APPROVED("PARTLY_APPROVED"),
    DECLINED("DECLINED"),
    AUTO_DECLINED("AUTO_DECLINED"),
    DECLINED_BY_USER("DECLINED_BY_USER"),
    COUPON("COUPON"),
    PURCHASED("PURCHASED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DiscountTaskStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DiscountTaskStatus fromValue(String value) {
        for (V1DiscountTaskStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
