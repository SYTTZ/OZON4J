package io.github.syttz.ozon4j.model.fbosupply;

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
public class V2DraftTimeslotInfoRequestSelectedClusterWarehouse {

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 存储库的标识符,只用于{@code DIRECT}类型的货物.
     */
    @JsonProperty("storage_warehouse_id")
    private Long storageWarehouseId;
}
