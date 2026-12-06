package io.github.syttz.ozon4j.model.receipt;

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
public class V1GetReceiptRequest {

    /**
     * 查克标识符. 通过 [/v1/receipts/seller/list]#operation/ReceiptsSellerList来获取参数值.
     */
    @JsonProperty("receipt_id")
    private String receiptId;
}
