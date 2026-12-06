package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1AssemblyFbsProductListRequest {

    @JsonProperty("filter")
    private V1AssemblyFbsProductListRequestFilter filter;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.例如,如果是{@code offset = 10},答案将从找到的元素11开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("sort_dir")
    private V1AssemblyFbsProductListRequestSortDirEnum sortDir;
}
