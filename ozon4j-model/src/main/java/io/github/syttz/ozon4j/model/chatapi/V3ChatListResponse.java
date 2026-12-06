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
public class V3ChatListResponse {

    /**
     * 聊天数据.
     */
    @JsonProperty("chats")
    private List<V3ChatInfo> chats;

    /**
     * 总数未读的消息.
     */
    @JsonProperty("total_unread_count")
    private Long totalUnreadCount;

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 答案中没有所有聊天回来的迹象: - {@code true} 使用新的 {@code cursor}参数进行重复查询,以获得其余聊天; - {@code false} 答案包含了查询中输入的所有过器聊天.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
