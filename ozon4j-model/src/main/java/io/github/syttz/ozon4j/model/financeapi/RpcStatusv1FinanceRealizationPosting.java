package io.github.syttz.ozon4j.model.financeapi;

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
public class RpcStatusv1FinanceRealizationPosting {

    /**
     * 这是错误代码.
     */
    @JsonProperty("code")
    private Integer code;

    /**
     * 更多关于错误的信息.
     */
    @JsonProperty("details")
    private List<io.github.syttz.ozon4j.model.apikey.ProtobufAny> details;

    /**
     * 错误描述: - {@code The requested report is too large. Use /v1/report/realization/posting/create.}  无法使用 [/v1/finance/realization/posting]来获取报表. - {@code Request validation error: invalid GetRealizationReportPostingRequest.Month: value must be inside range [1, 12]}  月份的误值. - {@code Year, Month, and Day parameters describe an un-representable DateTime.}  不正日期. - {@code Request validation error: invalid GetRealizationReportPostingRequest.Year: value must be greater than or equal to 2023}  不正年. 报表可从现在到2023年8月.
     */
    @JsonProperty("message")
    private String message;
}
