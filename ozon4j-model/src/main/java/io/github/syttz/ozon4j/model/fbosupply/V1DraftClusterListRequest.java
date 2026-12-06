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
public class V1DraftClusterListRequest {

    /**
     * 集群标识符.
     */
    @JsonProperty("cluster_ids")
    private List<Long> clusterIds;

    @JsonProperty("cluster_type")
    private V1ClusterType clusterType;
}
