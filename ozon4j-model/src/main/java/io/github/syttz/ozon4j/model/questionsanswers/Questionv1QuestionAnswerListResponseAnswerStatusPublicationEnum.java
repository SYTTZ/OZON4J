package io.github.syttz.ozon4j.model.questionsanswers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 答案发布状态: - {@code PUBLISHED}  已发布; - {@code AWAITING_MODERATION}  期待进行调节; - {@code MODERATION_FAILED}  没有进行调节; - {@code DUPLICATE}  双倍.
 */
public enum Questionv1QuestionAnswerListResponseAnswerStatusPublicationEnum {

    PUBLISHED("PUBLISHED"),
    AWAITING_MODERATION("AWAITING_MODERATION"),
    MODERATION_FAILED("MODERATION_FAILED"),
    DUPLICATE("DUPLICATE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Questionv1QuestionAnswerListResponseAnswerStatusPublicationEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Questionv1QuestionAnswerListResponseAnswerStatusPublicationEnum fromValue(String value) {
        for (Questionv1QuestionAnswerListResponseAnswerStatusPublicationEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
