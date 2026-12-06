package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 聊天类型: - {@code UNSPECIFIED} 未确定; - {@code SELLER_SUPPORT}  支持的聊天; - {@code BUYER_SELLER}  聊天与买家; - {@code BUYER_SELLER_SELECT}  聊天与买家的订单 Ozon Select; - {@code SELLER_API_UPDATES}  聊天与 Seller API更新; - {@code SELLER_API_NOTIFICATIONS}  聊天与 Seller API通知; - {@code SELLER_NOTIFICATION_LOGISTICS}  聊天与 Ozon 交付通知; - {@code SELLER_NOTIFICATION_UPDATE_CONTENT}  聊天与属性类型模型变化通知; - 聊天与Ozon个人经理; - {@code SELLER_BUSINESS_DEVELOPMENT_GROUP}聊天与Ozon业务开发小组.
 */
public enum ChatInfoChatTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SELLER_SUPPORT("SELLER_SUPPORT"),
    BUYER_SELLER("BUYER_SELLER"),
    BUYER_SELLER_SELECT("BUYER_SELLER_SELECT"),
    SELLER_API_UPDATES("SELLER_API_UPDATES"),
    SELLER_API_NOTIFICATIONS("SELLER_API_NOTIFICATIONS"),
    SELLER_NOTIFICATION_LOGISTICS("SELLER_NOTIFICATION_LOGISTICS"),
    SELLER_NOTIFICATION_UPDATE_CONTENT("SELLER_NOTIFICATION_UPDATE_CONTENT"),
    SELLER_PERSONAL_MANAGER_UNITY_CRM("SELLER_PERSONAL_MANAGER_UNITY_CRM"),
    SELLER_BUSINESS_DEVELOPMENT_GROUP("SELLER_BUSINESS_DEVELOPMENT_GROUP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ChatInfoChatTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ChatInfoChatTypeEnum fromValue(String value) {
        for (ChatInfoChatTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
