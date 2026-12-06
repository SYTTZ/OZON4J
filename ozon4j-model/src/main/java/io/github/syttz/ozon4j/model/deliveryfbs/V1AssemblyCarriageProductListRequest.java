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
public class V1AssemblyCarriageProductListRequest {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private V1AssemblyCarriageProductListRequestFilter filter;

    /**
     * 页面上的值数量.
     *
     * 取值范围：最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;
}
