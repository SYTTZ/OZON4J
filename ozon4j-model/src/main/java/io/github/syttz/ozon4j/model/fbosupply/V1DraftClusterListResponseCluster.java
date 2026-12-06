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
public class V1DraftClusterListResponseCluster {

    /**
     * 集群标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 关于集团库存的信息.
     */
    @JsonProperty("logistic_clusters")
    private List<DraftClusterListResponseLogisticCluster> logisticClusters;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 集群的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 集群类型: - 俄罗斯的{@code CLUSTER_TYPE_OZON} 集群, - 东盟的{@code CLUSTER_TYPE_CIS} 集群.
     */
    @JsonProperty("type")
    private V1DraftClusterListResponseClusterType type;
}
