package io.github.syttz.ozon4j.model.pricingstrategy;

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
public class V1GetStrategyListRequest {

    /**
     * 列表页面是下载策略的页面.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 页面上最多的策略数量. 允许的值是从{@code 1}到{@code 50}.
     */
    @JsonProperty("limit")
    private Long limit;
}
