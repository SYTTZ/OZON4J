package io.github.syttz.ozon4j.model.notification;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Notificationv1UpdateNotificationRequestTypeEnum {

    TYPE_NEW_MESSAGE("TYPE_NEW_MESSAGE"),
    TYPE_UPDATE_MESSAGE("TYPE_UPDATE_MESSAGE"),
    TYPE_MESSAGE_READ("TYPE_MESSAGE_READ"),
    TYPE_CHAT_CLOSED("TYPE_CHAT_CLOSED"),
    TYPE_NEW_POSTING("TYPE_NEW_POSTING"),
    TYPE_POSTING_CANCELLED("TYPE_POSTING_CANCELLED"),
    TYPE_STATE_CHANGED("TYPE_STATE_CHANGED"),
    TYPE_DELIVERY_DATE_CHANGED("TYPE_DELIVERY_DATE_CHANGED"),
    TYPE_CUTOFF_DATE_CHANGED("TYPE_CUTOFF_DATE_CHANGED"),
    TYPE_CREATE_ITEM("TYPE_CREATE_ITEM"),
    TYPE_UPDATE_ITEM("TYPE_UPDATE_ITEM"),
    TYPE_CREATE_OR_UPDATE_ITEM("TYPE_CREATE_OR_UPDATE_ITEM"),
    TYPE_STOCKS_CHANGED("TYPE_STOCKS_CHANGED"),
    TYPE_FBO_POSTING_NEW("TYPE_FBO_POSTING_NEW"),
    TYPE_FBO_POSTING_CANCELLED("TYPE_FBO_POSTING_CANCELLED"),
    TYPE_FBO_POSTING_STATE_CHANGED("TYPE_FBO_POSTING_STATE_CHANGED"),
    TYPE_FBO_POSTING_DELIVERY_DATE_CHANGED("TYPE_FBO_POSTING_DELIVERY_DATE_CHANGED"),
    TYPE_FBO_STOCKS_CHANGED("TYPE_FBO_STOCKS_CHANGED"),
    TYPE_ORDER_NEW("TYPE_ORDER_NEW"),
    TYPE_ORDER_CANCELLED("TYPE_ORDER_CANCELLED"),
    TYPE_ORDER_STATE_CHANGED("TYPE_ORDER_STATE_CHANGED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Notificationv1UpdateNotificationRequestTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Notificationv1UpdateNotificationRequestTypeEnum fromValue(String value) {
        for (Notificationv1UpdateNotificationRequestTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
