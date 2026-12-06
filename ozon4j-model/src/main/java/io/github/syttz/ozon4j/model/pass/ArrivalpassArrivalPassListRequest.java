package io.github.syttz.ozon4j.model.pass;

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
public class ArrivalpassArrivalPassListRequest {

    /**
     * 用于获取后续数据的游标.
     */
    @JsonProperty("cursor")
    private String cursor;

    @JsonProperty("filter")
    private ArrivalPassListRequestFilter filter;

    /**
     * 限制了答案记录数量.
     *
     * 取值范围：最小值 1，最大值 1000。
     *
     * 默认值：1000
     */
    @JsonProperty("limit")
    private Integer limit;
}
