package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class Postingv1PostingFbpListRequest {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private Postingv1PostingFbpListRequestFilter filter;

    /**
     * 答案中的数值.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 根据发送的分类参数: - 根据最后一次变更状态的日期,{@code last_change_status_date} ; - 根据处理开始的日期,{@code in_process_at}.
     */
    @JsonProperty("sort_by")
    private String sortBy;

    @JsonProperty("sort_dir")
    private Postingv1PostingFbpListRequestSortDirEnum sortDir;
}
