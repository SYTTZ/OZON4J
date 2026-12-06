package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 详细说明.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinanceCashFlowStatementListResponseDetailsOthers {

    /**
     * 可能的含义: - {@code MarketplaceRedistributionOfAcquiringOperation}  收取收费, - {@code MarketplaceSellerCompensationLossOfGoodsOperation}   损失商品的赔偿, - {@code MarketplaceSellerCorrectionOperation}  调整服务价格, - {@code OperationCorrectionSeller}  查询互联账单, - {@code OperationMarketplaceWithHoldingForUndeliverableGoods}  商品的拖欠赔偿, - {@code OperationClaim}   索赔费用.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 按手术费用.
     */
    @JsonProperty("price")
    private Double price;
}
