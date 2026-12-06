package io.github.syttz.ozon4j.model.fbs;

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
public class GetEtgbResponseResult {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    @JsonProperty("etgb")
    private GetEtgbResponseResultEtgb etgb;
}
