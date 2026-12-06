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
public class DraftCreateInfoResponseCluster {

    /**
     * 集群的名称.
     */
    @JsonProperty("cluster_name")
    private String clusterName;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 供应类型: - {@code CROSSDOCK} 跨道кинг; - {@code DIRECT} 直线; - {@code MULTI_CLUSTER} 多个集群.
     */
    @JsonProperty("supply_type")
    private DraftCreateInfoResponseClusterSupplytype supplyType;

    /**
     * 房间的存储库.
     */
    @JsonProperty("warehouses")
    private List<ClusterWarehouse> warehouses;
}
