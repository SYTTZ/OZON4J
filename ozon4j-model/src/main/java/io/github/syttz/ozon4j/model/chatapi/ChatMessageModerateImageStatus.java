package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 图像调节状态: - {@code SUCCESS} 通过调节; - {@code MODERATION} 在调节; - {@code FAILED} 没有通过调节.
 */
public enum ChatMessageModerateImageStatus {

    SUCCESS("SUCCESS"),
    MODERATION("MODERATION"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ChatMessageModerateImageStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ChatMessageModerateImageStatus fromValue(String value) {
        for (ChatMessageModerateImageStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
