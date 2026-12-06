package io.github.syttz.ozon4j.model.betamethod;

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
public class Productv1ProductVisibilitySetResponseItems {

    @JsonProperty("select_permission")
    private Productv1ProductVisibilitySetResponseItemsSelectPermissionEnum selectPermission;

    @JsonProperty("seller_item_placement")
    private Productv1ProductVisibilitySetResponseItemsSellerItemPlacementEnum sellerItemPlacement;

    /**
     * 销售者设置的可见性值列表: - {@code UNSPECIFIED} 未确定; - {@code OZON} 仅为Ozon; - {@code SELECT} 仅为Select.
     */
    @JsonProperty("seller_item_placement_list")
    private List<Productv1ProductVisibilitySetResponseItemsSellerItemPlacementListEnum> sellerItemPlacementList;

    @JsonProperty("showcases_visibility")
    private Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityEnum showcasesVisibility;

    /**
     * 显示商品的展示物表: - 没有确定{@code UNSPECIFIED} ; - 仅为Ozon的{@code OZON} ; - 仅为Select的{@code SELECT}.
     */
    @JsonProperty("showcases_visibility_list")
    private List<Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityListEnum> showcasesVisibilityList;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 警告.
     */
    @JsonProperty("warnings")
    private List<String> warnings;
}
