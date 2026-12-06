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
public class V2DraftSupplyCreateRequest {

    /**
     * 设计的标识符是[/v2/draft/create/info]#operation/DraftCreateInfo).
     */
    @JsonProperty("draft_id")
    private Long draftId;

    /**
     * 集团和集团库存信息.可以将一个集团交往交叉码头和直送,或者将所有集团列表交往多个集团.
     */
    @JsonProperty("selected_cluster_warehouses")
    private List<V2DraftSupplyCreateRequestSelectedClusterWarehouse> selectedClusterWarehouses;

    @JsonProperty("timeslot")
    private V2DraftSupplyCreateRequestTimeslot timeslot;

    /**
     * 供应类型: - {@code CROSSDOCK} 跨道кинг; - {@code DIRECT} 直线; - {@code MULTI_CLUSTER} 多个集群.
     */
    @JsonProperty("supply_type")
    private V2DraftSupplyCreateRequestSupplytype supplyType;
}
