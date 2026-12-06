package io.github.syttz.ozon4j.model.deliveryrfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostingFbsPostingTrackingNumberSetRequest {

    /**
     * 配对的行列,发送标识符,
     */
    @JsonProperty("tracking_numbers")
    private List<FbsPostingTrackingNumberSetRequestTrackingNumber> trackingNumbers;
}
