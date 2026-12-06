package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品信息在文件中.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsSummary {

    @JsonProperty("approved_amount")
    private Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsSummaryApprovedAmount approvedAmount;

    /**
     * 商定的商品数量
     */
    @JsonProperty("approved_quantity")
    private Integer approvedQuantity;

    /**
     * 申请的商品数量
     */
    @JsonProperty("declared_quantity")
    private Integer declaredQuantity;

    @JsonProperty("fact_amount")
    private Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsSummaryFactAmount factAmount;

    /**
     * 收到的商品数量.
     */
    @JsonProperty("fact_quantity")
    private Integer factQuantity;

    /**
     * 商品的总数.
     */
    @JsonProperty("sku_quantity")
    private Integer skuQuantity;

    /**
     * 剩余的数量未被确定.
     */
    @JsonProperty("unidentified_quantity")
    private Integer unidentifiedQuantity;
}
