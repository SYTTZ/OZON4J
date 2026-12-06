package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于集团的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1DraftCrossdockCreateRequestClusterInfo {

    /**
     * 货物供应申请的商品组件.
     */
    @JsonProperty("items")
    private List<V1DraftCrossdockCreateRequestClusterInfoItem> items;

    /**
     * 设置集群标识符. 通过 [/v1/cluster/list]#operation/SupplyDraftAPI_DraftClusterList来获取参数值.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;
}
