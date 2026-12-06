package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 供应的原因代码: - {@code DECLINE_REASON_CODE_UNSPECIFIED} 未确定; - {@code CANNOT_CREATE_SUPPLY_ON_TPF} 未能在3PF方面建立供应; - {@code DROP_OFF_POINT_CLOSED} 滴-off点关闭; - {@code CODE_SUPPLY_LOST} 供应丢失; - {@code COURIER_PICK_UP_REJECTED_BY_SELLER} 卖家拒绝通过快递接收供应; - {@code BONDED_DOCUMENTS_REJECTED_BY_WAREHOUSE} 债券文件问题.
 */
public enum V1ArchiveDeclineReasonCode {

    DECLINE_REASON_CODE_UNSPECIFIED("DECLINE_REASON_CODE_UNSPECIFIED"),
    CANNOT_CREATE_SUPPLY_ON_TPF("CANNOT_CREATE_SUPPLY_ON_TPF"),
    DROP_OFF_POINT_CLOSED("DROP_OFF_POINT_CLOSED"),
    CODE_SUPPLY_LOST("CODE_SUPPLY_LOST"),
    COURIER_PICK_UP_REJECTED_BY_SELLER("COURIER_PICK_UP_REJECTED_BY_SELLER"),
    BONDED_DOCUMENTS_REJECTED_BY_WAREHOUSE("BONDED_DOCUMENTS_REJECTED_BY_WAREHOUSE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ArchiveDeclineReasonCode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ArchiveDeclineReasonCode fromValue(String value) {
        for (V1ArchiveDeclineReasonCode candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
