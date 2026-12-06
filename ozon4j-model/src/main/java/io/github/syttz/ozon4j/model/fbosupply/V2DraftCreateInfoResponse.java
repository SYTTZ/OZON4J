package io.github.syttz.ozon4j.model.fbosupply;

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
public class V2DraftCreateInfoResponse {

    /**
     * 集群.
     */
    @JsonProperty("clusters")
    private List<DraftCreateInfoResponseCluster> clusters;

    /**
     * 错误.
     */
    @JsonProperty("errors")
    private List<DraftCreateInfoResponseError> errors;

    @JsonProperty("status")
    private V2DraftCreateInfoResponseStatusEnum status;
}
