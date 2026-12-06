package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 箱的状态: - {@code UNSPECIFIED} 未表示; - {@code IN_STORAGE} 可出口; - {@code CONFIRMED} 已加入出口申请或可出口; - {@code APPROVAL}, {@code BLOCKED}, {@code PROCESSING}, {@code NOT_SHIPPED} 已准备出口; - {@code REMOVED}, {@code LOST_IN_TRANSIT}, {@code LOST} 丢失; - {@code SHIPPED} 在路上; - {@code COMPENSATED} 向卖家发送补偿; - {@code UTILIZED} 已被利用; - ZZX113X ZZ 被收藏; - {@code READY_FOR_DELIVERY} 在分类中心分类; - {@code GIVEN_OUT} 在快递员那里; - {@code DELIVERY_ATTEMPT_FAILED} 未能尝试送货; - {@code DELIVERED} 获取; - {@code DELIVERY_CANCELLED} 取消送货; - {@code UTILIZING} 在利用过程中; - {@code STORED_AT_DELIVERY_POINT} 在出口点; - {@code UNPACKED} 被拆散.
 */
public enum Returnv1BoxGetByBarcodeResponseStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    IN_STORAGE("IN_STORAGE"),
    CONFIRMED("CONFIRMED"),
    APPROVAL("APPROVAL"),
    BLOCKED("BLOCKED"),
    PROCESSING("PROCESSING"),
    REMOVED("REMOVED"),
    SHIPPED("SHIPPED"),
    COMPENSATED("COMPENSATED"),
    UTILIZED("UTILIZED"),
    LOADED("LOADED"),
    NOT_SHIPPED("NOT_SHIPPED"),
    LOST_IN_TRANSIT("LOST_IN_TRANSIT"),
    READY_FOR_DELIVERY("READY_FOR_DELIVERY"),
    GIVEN_OUT("GIVEN_OUT"),
    DELIVERY_ATTEMPT_FAILED("DELIVERY_ATTEMPT_FAILED"),
    DELIVERED("DELIVERED"),
    DELIVERY_CANCELLED("DELIVERY_CANCELLED"),
    UTILIZING("UTILIZING"),
    STORED_AT_DELIVERY_POINT("STORED_AT_DELIVERY_POINT"),
    LOST("LOST"),
    UNPACKED("UNPACKED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1BoxGetByBarcodeResponseStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1BoxGetByBarcodeResponseStateEnum fromValue(String value) {
        for (Returnv1BoxGetByBarcodeResponseStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
