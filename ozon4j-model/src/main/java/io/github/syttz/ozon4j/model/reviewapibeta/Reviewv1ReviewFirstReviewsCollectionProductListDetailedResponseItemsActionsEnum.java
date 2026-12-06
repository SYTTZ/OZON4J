package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsActionsEnum {

    UPDATE_TARGET("UPDATE_TARGET"),
    DELETE_ITEM("DELETE_ITEM"),
    CONTINUE_COLLECTING("CONTINUE_COLLECTING"),
    REPEAT_COLLECTING("REPEAT_COLLECTING"),
    STOP_COLLECTING("STOP_COLLECTING");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsActionsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsActionsEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsActionsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
