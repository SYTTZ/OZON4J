package io.github.syttz.ozon4j.model.polygonapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 现在的交货时间是几分钟.
 */
public enum V1PolygonTimeSetRequestCurrenttime {

    N15(15L),
    N30(30L),
    N45(45L),
    N60(60L),
    N90(90L),
    N120(120L),
    N150(150L);

    @JsonValue
    private final Long value;

    V1PolygonTimeSetRequestCurrenttime(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @JsonCreator
    public static V1PolygonTimeSetRequestCurrenttime fromValue(Long value) {
        for (V1PolygonTimeSetRequestCurrenttime candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
