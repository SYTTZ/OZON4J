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
public class ChatChatSendFileRequest {

    /**
     * 文件是以 base64为形式的.
     */
    @JsonProperty("base64_content")
    private String base64Content;

    /**
     * 聊天的标识符.
     */
    @JsonProperty("chat_id")
    private String chatId;

    /**
     * 扩展文件的名称.
     */
    @JsonProperty("name")
    private String name;
}
