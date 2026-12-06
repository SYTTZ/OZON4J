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
public class Reportv1CreateFinanceRealizationNumberPostingReportRequest {

    /**
     * 通过 [/v1/report/finance/realization/list](#operation/ReportFinanceRealizationList) 获取实现报表号码.
     */
    @JsonProperty("number")
    private String number;
}
