package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1SetPostingsRequest {

    /**
     * 运输标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 现在的发货列表.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;
}
