package io.github.syttz.ozon4j.model.sellerrating;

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
public class V1GetFBSRatingIndexInfoV1Response {

    /**
     * 货币代码是处理错误的代价.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 错误指数是每天的.
     */
    @JsonProperty("defects")
    private List<GetFBSRatingIndexInfoV1ResponseIndexDynamics> defects;

    /**
     * 错误指数的时间表.
     */
    @JsonProperty("index")
    private Double index;

    /**
     * 计算期开始日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("period_from")
    private String periodFrom;

    /**
     * 计算期结束日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("period_to")
    private String periodTo;

    /**
     * 期间的错误处理费用.
     */
    @JsonProperty("processing_costs_sum")
    private Double processingCostsSum;
}
