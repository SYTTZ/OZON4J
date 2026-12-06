package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetRealizationReportPostingResponse {

    @JsonProperty("header")
    private GetRealizationReportResponseV2Header header;

    /**
     * 报表表.
     */
    @JsonProperty("rows")
    private List<V1GetRealizationReportPostingResponseRow> rows;
}
