package io.github.syttz.ozon4j.model.premium;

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
public class V1GetRealizationReportByDayRequest {

    /**
     * 现在是个天.
     */
    @JsonProperty("day")
    private Integer day;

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
