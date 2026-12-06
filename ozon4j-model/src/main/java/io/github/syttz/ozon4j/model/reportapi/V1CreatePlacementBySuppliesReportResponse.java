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
public class V1CreatePlacementBySuppliesReportResponse {

    /**
     * 报表的唯一标识符. 为了获得报表,请将这个值输入到 [/v1/report/info]#operation/ReportAPI_ReportInfo.
     */
    @JsonProperty("code")
    private String code;
}
