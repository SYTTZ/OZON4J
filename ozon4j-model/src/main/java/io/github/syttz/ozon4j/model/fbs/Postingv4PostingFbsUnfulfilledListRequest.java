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
public class Postingv4PostingFbsUnfulfilledListRequest {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private Postingv4PostingFbsUnfulfilledListRequestFilter filter;

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("sort_dir")
    private Postingv4PostingFbsUnfulfilledListRequestSortDirEnum sortDir;

    /**
     * 要将地址从基里文中转换为拉丁文，请传 {@code true}
     */
    @JsonProperty("translit")
    private Boolean translit;

    @JsonProperty("with")
    private Postingv4PostingFbsUnfulfilledListRequestWith with;
}
