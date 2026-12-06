package io.github.syttz.ozon4j.model.financeapi;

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
public class V1GetRealizationReportPostingResponseRow {

    /**
     * 销售额的比例.
     */
    @JsonProperty("commission_ratio")
    private Double commissionRatio;

    @JsonProperty("delivery_commission")
    private RowItemCommission deliveryCommission;

    @JsonProperty("item")
    private RowItem item;

    @JsonProperty("return_commission")
    private RowItemCommissionReturn returnCommission;

    /**
     * 报表中的行号.
     */
    @JsonProperty("row_number")
    private Integer rowNumber;

    /**
     * 卖家的价格,包括折扣.
     */
    @JsonProperty("seller_price_per_instance")
    private Double sellerPricePerInstance;

    @JsonProperty("order")
    private RowItemOrder order;

    @JsonProperty("legal_entity_document")
    private RowItemLegalEntityDocument legalEntityDocument;
}
