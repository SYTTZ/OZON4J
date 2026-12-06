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
public class V3ChatHistoryRequest {

    /**
     * 聊天的标识符.
     */
    @JsonProperty("chat_id")
    private String chatId;

    /**
     * 信息分类的方向: - {@code Forward} 从旧到新. - {@code Backward} 从新到旧.默认值  {@code Backward}. 信息的数量可以设置在 {@code limit} 参数.
     */
    @JsonProperty("direction")
    private String direction;

    @JsonProperty("filter")
    private ChatHistoryRequestFilter filter;

    /**
     * 默认的消息标识符是{@code from_message_id}. 如果 {@code direction = Forward}.
     */
    @JsonProperty("from_message_id")
    private Long fromMessageId;

    /**
     * 答案中的消息数量.默认的值为50.
     */
    @JsonProperty("limit")
    private Long limit;
}
