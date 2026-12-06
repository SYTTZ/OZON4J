package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalyticsGetDataResponseResult {

    /**
     * 数据集.
     */
    @JsonProperty("data")
    private List<AnalyticsDataRow> data;

    /**
     * 结果和平均值是指数.
     */
    @JsonProperty("totals")
    private List<Double> totals;
}
