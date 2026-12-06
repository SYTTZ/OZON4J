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
public class V3SupplyOrderListRequest {

    @JsonProperty("filter")
    private SupplyOrderListRequestFilter filter;

    /**
     * 页面上最后值的识别符. 在第一个查询时,请空置这个字段.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最小值 1，最大值 100。
     */
    @JsonProperty("limit")
    private Integer limit;

    @JsonProperty("sort_by")
    private SupplyOrderListRequestSortByEnum sortBy;

    @JsonProperty("sort_dir")
    private SupplyOrderListRequestSortDirEnum sortDir;
}
