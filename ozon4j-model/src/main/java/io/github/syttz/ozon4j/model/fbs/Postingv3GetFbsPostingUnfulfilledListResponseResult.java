package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv3GetFbsPostingUnfulfilledListResponseResult {

    /**
     * 电脑电脑是答案的.
     */
    @JsonProperty("count")
    private Long count;

    /**
     * 列出出货物,并详细说明每一个.
     */
    @JsonProperty("postings")
    private List<V3FbsPosting> postings;
}
