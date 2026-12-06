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
public class ChatRead {

    /**
     * 聊天的标识符.
     */
    @JsonProperty("chat_id")
    private String chatId;

    /**
     * 信息的标识符.
     */
    @JsonProperty("from_message_id")
    private Long fromMessageId;
}
