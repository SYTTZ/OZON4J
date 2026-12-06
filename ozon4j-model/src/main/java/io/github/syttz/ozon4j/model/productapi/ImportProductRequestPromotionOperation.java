package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 动作操作属性: - {@code ENABLE} 启动, - {@code DISABLE} 关闭, - {@code UNKNOWN} 没有改变任何东西,默认传输.
 */
public enum ImportProductRequestPromotionOperation {

    UNKNOWN("UNKNOWN"),
    ENABLE("ENABLE"),
    DISABLE("DISABLE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ImportProductRequestPromotionOperation(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ImportProductRequestPromotionOperation fromValue(String value) {
        for (ImportProductRequestPromotionOperation candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
