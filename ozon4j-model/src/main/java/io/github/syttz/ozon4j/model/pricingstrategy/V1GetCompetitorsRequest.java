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
public class V1GetCompetitorsRequest {

    /**
     * 竞争对手下载的列表页面.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * 允许从{@code 1}到{@code 50}的值.
     */
    @JsonProperty("limit")
    private Long limit;
}
