package io.github.syttz.ozon4j.model.notification;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 通知类型: - {@code TYPE_NEW_MESSAGE} 聊天中新消息; - {@code TYPE_UPDATE_MESSAGE} 聊天中消息的变化; - {@code TYPE_MESSAGE_READ} 您的消息被买家或支持阅读; - {@code TYPE_CHAT_CLOSED} 聊天关闭; - {@code TYPE_NEW_POSTING} 新发送; - {@code TYPE_POSTING_CANCELLED} 取消发送; - {@code TYPE_STATE_CHANGED} 改变发送状态; - {@code TYPE_DELIVERY_DATE_CHANGED} 改变发送交付日期; - {@code TYPE_CUTOFF_DATE_CHANGED}  改变发货日期; - {@code TYPE_CREATE_ITEM}  创建商品或创建时错误; - {@code TYPE_UPDATE_ITEM} 更新商品或更新时错误; - {@code TYPE_CREATE_OR_UPDATE_ITEM} 创建和更新商品或过程中的错误; - {@code TYPE_STOCKS_CHANGED}  改变卖家仓库上的残留; - {@code TYPE_FBO_POSTING_NEW} 新发货 FBO; - {@code TYPE_FBO_POSTING_CANCELLED} 取消 FBO发货; - {@code TYPE_FBO_POSTING_STATE_CHANGED} 改变FBO发送状态; - {@code TYPE_FBO_POSTING_DELIVERY_DATE_CHANGED} 改变FBO发送日期; - {@code TYPE_FBO_STOCKS_CHANGED} 改变Ozon仓库剩余; - {@code TYPE_ORDER_NEW} 新订单; - {@code TYPE_ORDER_CANCELLED} 取消订单; - {@code TYPE_ORDER_STATE_CHANGED} 改变订单状态.
 */
public enum Notificationv1NotificationListResponseNotificationNotificationTypeTypeEnum {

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

    Notificationv1NotificationListResponseNotificationNotificationTypeTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Notificationv1NotificationListResponseNotificationNotificationTypeTypeEnum fromValue(String value) {
        for (Notificationv1NotificationListResponseNotificationNotificationTypeTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
