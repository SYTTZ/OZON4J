package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv3GetFbsPostingUnfulfilledListRequest {

    /**
     * 排序方向: - 随着增长的{@code asc},随着减少的{@code desc}.
     */
    @JsonProperty("dir")
    private String dir;

    @JsonProperty("filter")
    private Postingv3GetFbsPostingUnfulfilledListRequestFilter filter;

    /**
     * 答案中的值数: - 最多1000, - 最少1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("with")
    private Postingv3FbsPostingWithParams with;
}
