package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 报表的形成时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportMarkedProductsSalesCreateRequestDate {

    /**
     * 报表期开始日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 报表期结束日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("to")
    private String to;
}
