package io.github.syttz.ozon4j.model.cancellationapi;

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
public class V2GetConditionalCancellationListV2Request {

    @JsonProperty("filters")
    private GetConditionalCancellationListV2RequestFilters filters;

    /**
     * 页面上最后值标识符. 完成第一个查询时,请将这个字段空置.
     */
    @JsonProperty("last_id")
    private Long lastId;

    /**
     * 答复申请数量.
     *
     * 取值范围：最大值 500。
     */
    @JsonProperty("limit")
    private Integer limit;

    @JsonProperty("with")
    private GetConditionalCancellationListV2RequestWith with;
}
