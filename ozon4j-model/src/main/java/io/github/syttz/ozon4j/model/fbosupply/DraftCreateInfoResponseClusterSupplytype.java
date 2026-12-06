package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 供应类型: - {@code CROSSDOCK} 跨道кинг; - {@code DIRECT} 直线; - {@code MULTI_CLUSTER} 多个集群.
 */
public enum DraftCreateInfoResponseClusterSupplytype {

    CROSSDOCK("CROSSDOCK"),
    DIRECT("DIRECT"),
    MULTI_CLUSTER("MULTI_CLUSTER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DraftCreateInfoResponseClusterSupplytype(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DraftCreateInfoResponseClusterSupplytype fromValue(String value) {
        for (DraftCreateInfoResponseClusterSupplytype candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
