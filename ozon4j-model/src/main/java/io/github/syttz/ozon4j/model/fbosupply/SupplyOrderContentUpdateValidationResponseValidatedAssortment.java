package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于商品的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderContentUpdateValidationResponseValidatedAssortment {

    /**
     * 收到的商品.
     */
    @JsonProperty("approved_items")
    private List<SupplyOrderContentUpdateValidationResponseApprovedItems> approvedItems;

    /**
     * 没有收到的商品.
     */
    @JsonProperty("rejected_items")
    private List<SupplyOrderContentUpdateValidationResponseRejectedItems> rejectedItems;

    /**
     * 收到的商品数量.
     */
    @JsonProperty("total_approved_item_count")
    private Integer totalApprovedItemCount;

    /**
     * 已接受的商品单位数量
     */
    @JsonProperty("total_approved_quantity")
    private Integer totalApprovedQuantity;

    /**
     * 收到的货物数量,以升计.
     */
    @JsonProperty("total_approved_volume_in_litres")
    private Double totalApprovedVolumeInLitres;

    /**
     * 没有接受的商品数量.
     */
    @JsonProperty("total_rejected_item_count")
    private Integer totalRejectedItemCount;

    /**
     * 商品量有限制.
     */
    @JsonProperty("total_restricted_item_count")
    private Integer totalRestrictedItemCount;
}
