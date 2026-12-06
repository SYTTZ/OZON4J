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
public class V1DraftCrossdockCreateRequest {

    @JsonProperty("cluster_info")
    private V1DraftCrossdockCreateRequestClusterInfo clusterInfo;

    @JsonProperty("deletion_sku_mode")
    private V1DraftCrossdockCreateRequestDeleteSkuModeEnum deletionSkuMode;

    @JsonProperty("delivery_info")
    private V1DraftCrossdockCreateRequestDeliveryInfo deliveryInfo;
}
