package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3ChatInfo {

    @JsonProperty("chat")
    private V3ChatDetailsInfo chat;

    /**
     * 聊天中第一个未读的消息的身份标识符.
     */
    @JsonProperty("first_unread_message_id")
    private Long firstUnreadMessageId;

    /**
     * 聊天中最后一次消息的标识符.
     */
    @JsonProperty("last_message_id")
    private Long lastMessageId;

    /**
     * 聊天中未读的消息数量.
     */
    @JsonProperty("unread_count")
    private Long unreadCount;
}
