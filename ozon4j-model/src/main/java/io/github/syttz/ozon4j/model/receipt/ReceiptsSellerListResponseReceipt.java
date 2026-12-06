package io.github.syttz.ozon4j.model.receipt;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class ReceiptsSellerListResponseReceipt {

    /**
     * 支票的创建日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("operation_type")
    private ReceiptsSellerListResponseReceiptOperationTypeEnum operationType;

    /**
     * 订单的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 查看了父母的证据.
     */
    @JsonProperty("parent_receipt_id")
    private String parentReceiptId;

    /**
     * 发货号码.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;

    /**
     * 查克的标识符.
     */
    @JsonProperty("receipt_id")
    private String receiptId;

    /**
     * 这是一个支票号码.
     */
    @JsonProperty("receipt_number")
    private String receiptNumber;

    @JsonProperty("type")
    private ReceiptsSellerListResponseReceiptTypeEnum type;

    /**
     * 更新日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;
}
