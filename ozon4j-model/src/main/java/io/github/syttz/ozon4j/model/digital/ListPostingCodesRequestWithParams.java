package io.github.syttz.ozon4j.model.digital;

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
public class ListPostingCodesRequestWithParams {

    /**
     * 让{@code true}回复,然后再加上分析数据.
     */
    @JsonProperty("analytics_data")
    private Boolean analyticsData;

    /**
     * 给{@code true}供货单,
     */
    @JsonProperty("financial_data")
    private Boolean financialData;

    /**
     * 给{@code true}供货单法律信息.
     */
    @JsonProperty("legal_info")
    private Boolean legalInfo;
}
