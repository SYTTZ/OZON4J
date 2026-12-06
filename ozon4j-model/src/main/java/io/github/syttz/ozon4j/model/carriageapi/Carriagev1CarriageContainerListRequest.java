package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerListRequest {

    /**
     * 用于获取后续数据的游标.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private Carriagev1CarriageContainerListRequestFilter filter;

    /**
     * 答案中的值数量.
     *
     * 取值范围：最小值 1，最大值 300。
     */
    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("sort_dir")
    private Carriagev1CarriageContainerListRequestSortDirEnum sortDir;
}
