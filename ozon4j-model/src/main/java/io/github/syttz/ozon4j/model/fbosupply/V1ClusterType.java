package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 集群类型: - 俄罗斯的{@code CLUSTER_TYPE_OZON} 集群, - 东盟的{@code CLUSTER_TYPE_CIS} 集群.
 */
public enum V1ClusterType {

    CLUSTER_TYPE_OZON("CLUSTER_TYPE_OZON"),
    CLUSTER_TYPE_CIS("CLUSTER_TYPE_CIS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ClusterType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ClusterType fromValue(String value) {
        for (V1ClusterType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
