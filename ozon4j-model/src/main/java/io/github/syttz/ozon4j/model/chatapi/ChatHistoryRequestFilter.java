package io.github.syttz.ozon4j.model.chatapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通过传输过器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChatHistoryRequestFilter {

    /**
     * 信息的标识符.
     */
    @JsonProperty("message_ids")
    private List<Long> messageIds;
}
