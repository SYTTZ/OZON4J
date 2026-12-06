package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnalyticsDataRow {

    /**
     * 报表中的数据集.
     */
    @JsonProperty("dimensions")
    private List<AnalyticsDataRowDimension> dimensions;

    /**
     * 列表的数值.
     */
    @JsonProperty("metrics")
    private List<Double> metrics;
}
