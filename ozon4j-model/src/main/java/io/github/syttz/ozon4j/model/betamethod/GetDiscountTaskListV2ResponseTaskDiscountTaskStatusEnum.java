package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 优惠申请状态: - {@code ALL} 所有地位, - {@code NEW} 新, - {@code APPROVED} 批准, - {@code DECLINED} 拒绝.
 */
public enum GetDiscountTaskListV2ResponseTaskDiscountTaskStatusEnum {

    ALL("ALL"),
    NEW("NEW"),
    APPROVED("APPROVED"),
    DECLINED("DECLINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    GetDiscountTaskListV2ResponseTaskDiscountTaskStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GetDiscountTaskListV2ResponseTaskDiscountTaskStatusEnum fromValue(String value) {
        for (GetDiscountTaskListV2ResponseTaskDiscountTaskStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
