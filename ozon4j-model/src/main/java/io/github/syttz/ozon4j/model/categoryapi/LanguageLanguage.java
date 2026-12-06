package io.github.syttz.ozon4j.model.categoryapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 答案语言: - {@code EN} 英语, - {@code RU} 俄语, - {@code TR} 土耳其语, - {@code ZH_HANS} 中国语.默认使用俄语.
 */
public enum LanguageLanguage {

    DEFAULT("DEFAULT"),
    RU("RU"),
    EN("EN"),
    TR("TR"),
    ZH_HANS("ZH_HANS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    LanguageLanguage(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static LanguageLanguage fromValue(String value) {
        for (LanguageLanguage candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
