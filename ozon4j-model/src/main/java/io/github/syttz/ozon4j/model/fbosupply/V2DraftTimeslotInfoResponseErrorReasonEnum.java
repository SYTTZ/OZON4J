package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误的原因: - {@code UNSPECIFIED} 未确定; - {@code INVALID_CLUSTERS_COUNT} 未经计算中的所有集群转移; - {@code REQUESTED_PERIOD_MORE_THAN_MAX} 过期; - {@code INVALID_REQUESTED_CLUSTER_IDS} 已转移的集群在计算中没有. - {@code UNDEFINED} 未知错误.
 */
public enum V2DraftTimeslotInfoResponseErrorReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INVALID_CLUSTERS_COUNT("INVALID_CLUSTERS_COUNT"),
    REQUESTED_PERIOD_MORE_THAN_MAX("REQUESTED_PERIOD_MORE_THAN_MAX"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2DraftTimeslotInfoResponseErrorReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2DraftTimeslotInfoResponseErrorReasonEnum fromValue(String value) {
        for (V2DraftTimeslotInfoResponseErrorReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
