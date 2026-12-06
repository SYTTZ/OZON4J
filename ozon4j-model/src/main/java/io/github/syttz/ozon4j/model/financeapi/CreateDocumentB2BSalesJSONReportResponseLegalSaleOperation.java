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
public class CreateDocumentB2BSalesJSONReportResponseLegalSaleOperation {

    /**
     * 销售或退款金额
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 商品价格没有增值税.
     */
    @JsonProperty("cost_without_vat")
    private Double costWithoutVat;

    /**
     * 操作日期是{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date")
    private String date;

    /**
     * 电话号码.
     */
    @JsonProperty("gtd_number")
    private String gtdNumber;

    /**
     * 商品的产地.
     */
    @JsonProperty("origin_country")
    private String originCountry;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 销售或退款的价格是卢布.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 商品数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 现在我们要做什么?
     */
    @JsonProperty("rnpt_number")
    private String rnptNumber;

    @JsonProperty("type")
    private CreateDocumentB2BSalesJSONReportResponseLegalSaleOperationType type;

    /**
     * 收取给买家的税收.
     */
    @JsonProperty("vat_amount")
    private Double vatAmount;

    /**
     * 税收利率.
     */
    @JsonProperty("vat_rate")
    private Double vatRate;
}
