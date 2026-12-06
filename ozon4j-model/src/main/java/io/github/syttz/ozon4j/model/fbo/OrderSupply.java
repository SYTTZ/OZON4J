package io.github.syttz.ozon4j.model.fbo;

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
public class OrderSupply {

    /**
     * 如果交叉托管，则为 {@code true}
     */
    @JsonProperty("is_crossdock")
    private Boolean isCrossdock;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 供应组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    @JsonProperty("state")
    private OrderSupplyStateEnum state;

    @JsonProperty("storage_warehouse")
    private SupplyStorageWarehouse storageWarehouse;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    @JsonProperty("supply_tags")
    private SupplySupplyTags supplyTags;
}
