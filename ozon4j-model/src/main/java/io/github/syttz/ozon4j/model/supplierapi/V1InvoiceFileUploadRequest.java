package io.github.syttz.ozon4j.model.supplierapi;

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
public class V1InvoiceFileUploadRequest {

    /**
     * 账单是Base64编码的.
     */
    @JsonProperty("base64_content")
    private String base64Content;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
