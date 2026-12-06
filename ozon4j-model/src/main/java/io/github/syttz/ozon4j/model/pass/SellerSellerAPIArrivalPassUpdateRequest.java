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
public class SellerSellerAPIArrivalPassUpdateRequest {

    /**
     * 排名名.
     */
    @JsonProperty("arrival_passes")
    private List<SellerSellerAPIArrivalPassUpdateRequestArrivalPass> arrivalPasses;

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;
}
