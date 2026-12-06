package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItems {

    @JsonProperty("approved_amount")
    private Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItemsApprovedAmount approvedAmount;

    /**
     * 协议的商品数量.
     */
    @JsonProperty("approved_quantity")
    private Integer approvedQuantity;

    /**
     * 文件中申报的商品数量.
     */
    @JsonProperty("declared_quantity")
    private Integer declaredQuantity;

    @JsonProperty("fact_amount")
    private Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItemsFactAmount factAmount;

    /**
     * 收到的商品数量.
     */
    @JsonProperty("fact_quantity")
    private Integer factQuantity;

    @JsonProperty("sku_info")
    private Supplyorderv1SupplyOrderActProductGetResponseSupplyActsItemsSkuInfo skuInfo;
}
