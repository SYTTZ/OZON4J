package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 加入商品类型: - 自動增添{@code AUTO}; - 自動增添{@code SELLER}  自動增添.
 */
public enum Actionsv2ActionsProductsResponseProductAddModeEnum {

    SELLER("SELLER"),
    AUTO("AUTO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Actionsv2ActionsProductsResponseProductAddModeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Actionsv2ActionsProductsResponseProductAddModeEnum fromValue(String value) {
        for (Actionsv2ActionsProductsResponseProductAddModeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
