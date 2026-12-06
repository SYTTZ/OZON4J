package io.github.syttz.ozon4j.model.premium;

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
public class GetRealizationReportByDayResponseRow {

    /**
     * 销售额的比例.
     */
    @JsonProperty("commission_ratio")
    private Double commissionRatio;

    @JsonProperty("delivery_commission")
    private io.github.syttz.ozon4j.model.financeapi.RowItemCommission deliveryCommission;

    @JsonProperty("item")
    private io.github.syttz.ozon4j.model.financeapi.RowItem item;

    @JsonProperty("return_commission")
    private io.github.syttz.ozon4j.model.financeapi.RowItemCommissionReturn returnCommission;

    /**
     * 报表中的行号.
     */
    @JsonProperty("rowNumber")
    private Integer rowNumber;

    /**
     * 卖家的价格,包括折扣.
     */
    @JsonProperty("seller_price_per_instance")
    private Double sellerPricePerInstance;
}
