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
public class V1CreatePlacementByProductsReportRequest {

    /**
     * 报表期开始日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 报表期结束日期,以{@code YYYY-MM-DD}格式. 最长期  31天.
     */
    @JsonProperty("date_to")
    private String dateTo;
}
