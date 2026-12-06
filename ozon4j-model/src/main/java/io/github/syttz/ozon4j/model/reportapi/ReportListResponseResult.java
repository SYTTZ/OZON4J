package io.github.syttz.ozon4j.model.reportapi;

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
public class ReportListResponseResult {

    /**
     * 包含所有生成的数据.
     */
    @JsonProperty("reports")
    private List<ReportReport> reports;

    /**
     * 报表的总数.
     */
    @JsonProperty("total")
    private Integer total;
}
