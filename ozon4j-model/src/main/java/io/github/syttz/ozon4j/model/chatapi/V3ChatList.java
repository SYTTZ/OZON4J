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
public class V3ChatList {

    @JsonProperty("filter")
    private V3ChatListRequestFilter filter;

    /**
     * 答案中的值数量.默认值是30. 最长值是100.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;
}
