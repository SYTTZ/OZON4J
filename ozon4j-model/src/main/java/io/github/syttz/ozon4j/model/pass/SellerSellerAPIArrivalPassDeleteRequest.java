package io.github.syttz.ozon4j.model.pass;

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
public class SellerSellerAPIArrivalPassDeleteRequest {

    /**
     * 通过标识符.
     */
    @JsonProperty("arrival_pass_ids")
    private List<Long> arrivalPassIds;

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;
}
