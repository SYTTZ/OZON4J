package io.github.syttz.ozon4j.model.reportapi;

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
public class ReportReportListRequest {

    /**
     * 页面号码.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的值数: - 默认的值为  100, - 最大值为  1000.
     */
    @JsonProperty("page_size")
    private Integer pageSize;

    @JsonProperty("report_type")
    private ReportListRequestReportType reportType;
}
