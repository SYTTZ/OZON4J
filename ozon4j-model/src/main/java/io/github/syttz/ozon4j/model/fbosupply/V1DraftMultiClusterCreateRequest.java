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
public class V1DraftMultiClusterCreateRequest {

    /**
     * 关于集群的信息.
     */
    @JsonProperty("clusters_info")
    private List<V1DraftMultiClusterCreateRequestClusterInfo> clustersInfo;

    @JsonProperty("deletion_sku_mode")
    private V1DraftMultiClusterCreateRequestDeleteSkuModeEnum deletionSkuMode;

    @JsonProperty("delivery_info")
    private V1DraftMultiClusterCreateRequestDeliveryInfo deliveryInfo;
}
