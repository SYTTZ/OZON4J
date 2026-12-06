package io.github.syttz.ozon4j.model.fbo;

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
public class PostingGetFboPostingListRequest {

    /**
     * 排序方向: - 随着增长的{@code ASC},随着减少的{@code DESC}.
     */
    @JsonProperty("dir")
    private String dir;

    @JsonProperty("filter")
    private PostingGetFboPostingListRequestFilter filter;

    /**
     * 答案中的值数: - 最多1000, - 最少1.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.例如,如果{@code offset = 10},答案将从第11个元素开始.最大值是20000.
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * 如果已启用基里文中转换地址为拉丁文 {@code true}.
     */
    @JsonProperty("translit")
    private Boolean translit;

    @JsonProperty("with")
    private PostingFboPostingWithParams with;
}
