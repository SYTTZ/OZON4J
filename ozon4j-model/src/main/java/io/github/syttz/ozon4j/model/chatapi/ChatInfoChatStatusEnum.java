package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 聊天状态: - {@code All} 所有聊天; - {@code OPENED} 开放聊天; - {@code CLOSED} 闭式聊天; - {@code UNSPECIFIED} 未确定.
 */
public enum ChatInfoChatStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    OPENED("OPENED"),
    CLOSED("CLOSED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ChatInfoChatStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ChatInfoChatStatusEnum fromValue(String value) {
        for (ChatInfoChatStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
