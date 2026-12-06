package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于账单的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateDocumentB2BSalesJSONReportResponseInvoiceInfo {

    /**
     * 卖家的账单日期是{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("date")
    private String date;

    /**
     * 卖家的账单号.
     */
    @JsonProperty("number")
    private String number;

    /**
     * 犯罪或犯罪的身份.
     */
    @JsonProperty("status")
    private String status;

    @JsonProperty("type")
    private CreateDocumentB2BSalesJSONReportResponseInvoiceInfoType type;
}
