package io.github.syttz.ozon4j.model.fbosupply;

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
public class V2DraftTimeslotInfoResponse {

    @JsonProperty("error_reason")
    private V2DraftTimeslotInfoResponseErrorReasonEnum errorReason;

    @JsonProperty("result")
    private DraftTimeslotInfoResponseResult result;
}
