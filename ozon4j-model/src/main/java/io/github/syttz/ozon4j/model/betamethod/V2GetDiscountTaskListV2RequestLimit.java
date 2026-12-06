package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 页面上最多的申请数量.
 */
public enum V2GetDiscountTaskListV2RequestLimit {

    N5(5L),
    N10(10L),
    N15(15L),
    N20(20L),
    N30(30L),
    N50(50L);

    @JsonValue
    private final Long value;

    V2GetDiscountTaskListV2RequestLimit(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @JsonCreator
    public static V2GetDiscountTaskListV2RequestLimit fromValue(Long value) {
        for (V2GetDiscountTaskListV2RequestLimit candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
