package io.github.syttz.ozon4j.model.betamethod;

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
public class V1GetSupplierReturnsSummaryReportRequest {

    /**
     * 报表期开始日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 报表期结束日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date_to")
    private String dateTo;

    /**
     * 页面上最后值的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 答案中的元素数量.
     *
     * 取值范围：最小值 1，最大值 500。
     */
    @JsonProperty("limit")
    private Integer limit;
}
