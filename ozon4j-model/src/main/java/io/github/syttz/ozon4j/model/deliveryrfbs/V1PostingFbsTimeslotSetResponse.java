package io.github.syttz.ozon4j.model.deliveryrfbs;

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
public class V1PostingFbsTimeslotSetResponse {

    /**
     * 如果时间已更改，则为 {@code true}
     */
    @JsonProperty("result")
    private Boolean result;
}
