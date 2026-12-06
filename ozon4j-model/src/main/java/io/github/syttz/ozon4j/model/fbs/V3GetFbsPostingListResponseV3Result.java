package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 许多发射.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3GetFbsPostingListResponseV3Result {

    /**
     * 答案中返回不到全部发送数组: - {@code true} 需要重新查询另一个值的 {@code offset},以获取其他发送信息; - {@code false} 返回了整个发送数组的过器,这是被指定在查询中.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 关于发送信息.
     */
    @JsonProperty("postings")
    private List<V3FbsPosting> postings;
}
