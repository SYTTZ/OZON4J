package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 聊天状态过器: - {@code All} 所有聊天; - {@code Opened} 开放聊天; - {@code Closed} 闭式聊天.
 */
public enum V3ChatListRequestFilterChatStatus {

    ALL("ALL"),
    OPENED("OPENED"),
    CLOSED("CLOSED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V3ChatListRequestFilterChatStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V3ChatListRequestFilterChatStatus fromValue(String value) {
        for (V3ChatListRequestFilterChatStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
