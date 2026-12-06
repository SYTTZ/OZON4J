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
public class V1CreateDocumentB2BSalesJSONReportResponse {

    /**
     * 报表期开始日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 报表期结束日期以{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date_to")
    private String dateTo;

    /**
     * 清单的账单.
     */
    @JsonProperty("invoices")
    private List<CreateDocumentB2BSalesJSONReportResponseLegalSaleInvoice> invoices;

    @JsonProperty("seller_info")
    private CreateDocumentB2BSalesJSONReportResponseSellerInfo sellerInfo;
}
