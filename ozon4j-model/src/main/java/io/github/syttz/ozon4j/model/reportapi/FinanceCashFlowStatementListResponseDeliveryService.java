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
public class FinanceCashFlowStatementListResponseDeliveryService {

    /**
     * 运营名称. 可能的含义: - {@code MarketplaceServiceItemDirectFlowLogisticSum} 物流, - {@code MarketplaceServiceItemDirectFlowLogisticDC} 物流, - {@code MarketplaceServiceItemDropoff} 处理送货 Drop-off, - {@code MarketplaceServiceItemDirectFlowTrans}  магистра路, - {@code MarketplaceServiceDCFlowTrans} 中央 магистра路, - {@code MarketplaceServiceItemFulfillment} 订单组装, - {@code MarketplaceServiceItemDelivToCustomer} 最后一英里.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 按手术费用.
     */
    @JsonProperty("price")
    private Double price;
}
