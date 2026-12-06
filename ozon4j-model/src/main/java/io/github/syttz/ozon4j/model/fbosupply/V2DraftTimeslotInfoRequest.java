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
public class V2DraftTimeslotInfoRequest {

    /**
     * 时间段的开始日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 时间表的终止日期. 现在的时间表最长的时间为28天.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date_to")
    private String dateTo;

    /**
     * 设计的标识符是[/v2/draft/create/info]#operation/DraftCreateInfo).
     */
    @JsonProperty("draft_id")
    private Long draftId;

    /**
     * 供应类型: - {@code CROSSDOCK} 跨道кинг; - {@code DIRECT} 直线; - {@code MULTI_CLUSTER} 多个集群.
     */
    @JsonProperty("supply_type")
    private V2DraftTimeslotInfoRequestSupplytype supplyType;

    /**
     * 集团和集团库存信息.可以将一个集团交往交叉码头和直送,或者将所有集团列表交往多个集团.
     */
    @JsonProperty("selected_cluster_warehouses")
    private List<V2DraftTimeslotInfoRequestSelectedClusterWarehouse> selectedClusterWarehouses;
}
