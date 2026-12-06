package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 转换率: - {@code GRADES_NONE} 预计将会出货; - {@code GRADES_NOSALES} 没有销售; - {@code GRADES_GREEN} 绿色,好; - {@code GRADES_YELLOW} 黄色,中; - {@code GRADES_RED} 红色,坏; - {@code GRADES_CRITICAL} 危急.
 */
public enum V1AnalyticsTurnoverStocksResponseItemTurnovergrade {

    GRADES_NONE("GRADES_NONE"),
    GRADES_NOSALES("GRADES_NOSALES"),
    GRADES_GREEN("GRADES_GREEN"),
    GRADES_YELLOW("GRADES_YELLOW"),
    GRADES_RED("GRADES_RED"),
    GRADES_CRITICAL("GRADES_CRITICAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsTurnoverStocksResponseItemTurnovergrade(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsTurnoverStocksResponseItemTurnovergrade fromValue(String value) {
        for (V1AnalyticsTurnoverStocksResponseItemTurnovergrade candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
