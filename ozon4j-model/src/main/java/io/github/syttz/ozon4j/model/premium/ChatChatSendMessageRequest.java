package io.github.syttz.ozon4j.model.premium;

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
public class ChatChatSendMessageRequest {

    /**
     * 聊天的标识符.
     */
    @JsonProperty("chat_id")
    private String chatId;

    /**
     * 简体文本格式的信息文本,从1到1000个字符.
     */
    @JsonProperty("text")
    private String text;
}
