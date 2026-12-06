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
public class FinanceCashFlowStatementListResponseReturnService {

    /**
     * 可能的含义: - {@code MarketplaceServiceItemReturnAfterDelivToCustomer} 回报处理, - {@code MarketplaceServiceItemReturnPartGoodsCustomer} 部分未购买处理, - {@code MarketplaceServiceItemReturnNotDelivToCustomer} 废弃和不需要的商品处理, - {@code MarketplaceServiceItemReturnFlowLogistic} 反转物流.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 按手术费用.
     */
    @JsonProperty("price")
    private Double price;
}
