package io.github.syttz.ozon4j.model.receipt;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class V1UploadReceiptRequest {

    /**
     * 文件内容是二进制的.
     */
    @JsonProperty("content")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private byte[] content;

    /**
     * 运算类型. 通过 [/v1/receipts/seller/list]#operation/ReceiptsSellerList来获取参数值.
     */
    @JsonProperty("operation_type")
    private String operationType;

    /**
     * 给我一个代币的标识符,给我一个代币的标识符,
     */
    @JsonProperty("parent_receipt_id")
    private String parentReceiptId;

    /**
     * 发货号码.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;

    /**
     * 这是一个支票号码.
     */
    @JsonProperty("receipt_number")
    private String receiptNumber;

    @JsonProperty("type")
    private V1UploadReceiptRequestTypeEnum type;
}
