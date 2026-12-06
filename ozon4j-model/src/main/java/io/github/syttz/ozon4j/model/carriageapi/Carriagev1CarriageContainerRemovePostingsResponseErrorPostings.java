package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerRemovePostingsResponseErrorPostings {

    /**
     * 错误的文字.
     */
    @JsonProperty("error_message")
    private String errorMessage;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
