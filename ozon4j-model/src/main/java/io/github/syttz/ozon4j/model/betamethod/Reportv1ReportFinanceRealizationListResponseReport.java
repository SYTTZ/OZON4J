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
public class Reportv1ReportFinanceRealizationListResponseReport {

    /**
     * 报表期开始.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 报表号码. 获取标识符: - 商品销售报表  方法 [/v1/report/finance/realization/number/create](#operation/CreateFinanceRealizationNumberReport); - 商品销售后的报表 方法 [/v1/report/finance/realization/number/posting/create](#operation/CreateFinanceRealizationNumberPostingReport). 查看
     */
    @JsonProperty("number")
    private String number;

    /**
     * 报表期结束.
     */
    @JsonProperty("to")
    private String to;
}
