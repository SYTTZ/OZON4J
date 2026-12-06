package io.github.syttz.ozon4j.model.betamethod;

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
public class V1GetSupplierReturnsSummaryReportResponse {

    /**
     * 页面上最后一个值的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 商品信息.
     */
    @JsonProperty("returns_summary_report_rows")
    private List<V1GetSupplierReturnsSummaryReportResponseRow> returnsSummaryReportRows;
}
