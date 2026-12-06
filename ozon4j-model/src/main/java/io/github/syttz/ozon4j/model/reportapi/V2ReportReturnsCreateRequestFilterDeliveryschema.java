package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 按工作方案的过器: - {@code FBS} 返回自己的仓库. - {@code FBO} 返回市场仓库. - {@code ALL} 所有返回.
 */
public enum V2ReportReturnsCreateRequestFilterDeliveryschema {

    FBS("FBS"),
    FBO("FBO"),
    ALL("ALL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2ReportReturnsCreateRequestFilterDeliveryschema(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2ReportReturnsCreateRequestFilterDeliveryschema fromValue(String value) {
        for (V2ReportReturnsCreateRequestFilterDeliveryschema candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
