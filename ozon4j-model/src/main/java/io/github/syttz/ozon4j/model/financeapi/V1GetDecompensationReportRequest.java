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
public class V1GetDecompensationReportRequest {

    /**
     * 报表期为{@code YYYY-MM}.
     */
    @JsonProperty("date")
    private String date;

    @JsonProperty("language")
    private CompensationReportLanguage language;
}
