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
public class SupplyOrderDetailsResponseSupply {

    @JsonProperty("cancellation_allowability")
    private SupplyCancellationAllowability cancellationAllowability;

    @JsonProperty("content")
    private SupplyContent content;

    @JsonProperty("ettn_info")
    private SupplyETTN ettnInfo;

    /**
     * 如果交叉托管，则为 {@code true}
     */
    @JsonProperty("is_crossdock")
    private Boolean isCrossdock;

    @JsonProperty("overdue_reason")
    private SupplyOverdueReasonEnum overdueReason;

    @JsonProperty("storage_warehouse")
    private SupplyStorageWarehouse storageWarehouse;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    @JsonProperty("supply_state")
    private SupplyStateEnum supplyState;

    @JsonProperty("supply_tags")
    private SupplyTags supplyTags;
}
