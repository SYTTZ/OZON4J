package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3ChatHistoryResponse {

    /**
     * 标志着没有所有消息回复.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 根据查询器中的{@code direction}参数进行分类的消息列.
     */
    @JsonProperty("messages")
    private List<V3ChatMessage> messages;
}
