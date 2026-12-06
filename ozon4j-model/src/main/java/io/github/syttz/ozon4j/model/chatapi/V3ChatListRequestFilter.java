package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通过聊天选.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3ChatListRequestFilter {

    @JsonProperty("chat_status")
    private V3ChatListRequestFilterChatStatus chatStatus;

    /**
     * 通过未读的通讯选.
     */
    @JsonProperty("unread_only")
    private Boolean unreadOnly;
}
