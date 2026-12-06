package io.github.syttz.ozon4j.model.financeapi;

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
public class V1GetRealizationReportPostingRequest {

    /**
     * 一个月.
     */
    @JsonProperty("month")
    private Integer month;

    /**
     * 一年.
     */
    @JsonProperty("year")
    private Integer year;
}
