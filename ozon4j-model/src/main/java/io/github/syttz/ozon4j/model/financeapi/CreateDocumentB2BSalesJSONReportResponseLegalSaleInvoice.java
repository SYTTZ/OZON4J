package io.github.syttz.ozon4j.model.financeapi;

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
public class CreateDocumentB2BSalesJSONReportResponseLegalSaleInvoice {

    @JsonProperty("buyer_info")
    private CreateDocumentB2BSalesJSONReportResponseBuyer buyerInfo;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 货币代码.
     */
    @JsonProperty("currency_code")
    private Integer currencyCode;

    /**
     * 关于账单的信息.
     */
    @JsonProperty("info")
    private CreateDocumentB2BSalesJSONReportResponseInvoiceInfo info;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 关于这些行动的列表.
     */
    @JsonProperty("operations")
    private List<CreateDocumentB2BSalesJSONReportResponseLegalSaleOperation> operations;

    /**
     * 商品名称.
     */
    @JsonProperty("product_name")
    private String productName;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 条件标识的代码.
     */
    @JsonProperty("unit_code")
    private Integer unitCode;

    /**
     * 条件标志.
     */
    @JsonProperty("unit_name")
    private String unitName;
}
