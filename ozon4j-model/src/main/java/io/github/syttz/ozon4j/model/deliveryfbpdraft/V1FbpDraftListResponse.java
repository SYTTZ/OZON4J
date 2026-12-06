package io.github.syttz.ozon4j.model.deliveryfbpdraft;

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
public class V1FbpDraftListResponse {

    /**
     * 如果答案中并非所有重要内容都回来了，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 黑龙江人.
     */
    @JsonProperty("items")
    private List<V1FbpDraftListResponseItem> items;

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private Long lastId;
}
