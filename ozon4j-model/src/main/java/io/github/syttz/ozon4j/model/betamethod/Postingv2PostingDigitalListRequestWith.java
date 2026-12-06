package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 需要添加答案的额外字段.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv2PostingDigitalListRequestWith {

    /**
     * 要添加分析数据，请传 {@code true}
     */
    @JsonProperty("analytics_data")
    private Boolean analyticsData;

    /**
     * 要回答的财务数据，请传 {@code true}
     */
    @JsonProperty("financial_data")
    private Boolean financialData;

    /**
     * 要答案中添加法律信息，请传 {@code true}
     */
    @JsonProperty("legal_info")
    private Boolean legalInfo;
}
