package io.github.syttz.ozon4j.model.draftdirect;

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
public class V1FbpDraftDirectSellerDlvCreateRequest {

    /**
     * 商品的认证清单的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    @JsonProperty("delivery_details")
    private V1FbpDraftDirectSellerDlvCreateRequestDirectDetails deliveryDetails;

    /**
     * 货物量.
     */
    @JsonProperty("package_units_count")
    private Integer packageUnitsCount;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
