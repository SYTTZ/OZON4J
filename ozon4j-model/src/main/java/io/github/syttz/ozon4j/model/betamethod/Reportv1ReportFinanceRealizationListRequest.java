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
public class Reportv1ReportFinanceRealizationListRequest {

    /**
     * 报表期开始日期
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("from")
    private String from;

    /**
     * 报表期结束日期. 最长时间是31天.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("to")
    private String to;
}
