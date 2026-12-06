package io.github.syttz.ozon4j.model.sellerrating;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误类型: - 没有显示{@code UNSPECIFIED} ; - 由于卖家的错误而取消{@code SELLER_CANCELLATION} ; - 由于卖家的错误而取消{@code SELLER_DELAY}.
 */
public enum PostingErrorTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SELLER_CANCELLATION("SELLER_CANCELLATION"),
    SELLER_DELAY("SELLER_DELAY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    PostingErrorTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PostingErrorTypeEnum fromValue(String value) {
        for (PostingErrorTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
