package io.github.syttz.ozon4j.model.rfbsreturns;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 申请数据.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReturnsRfbsListResponseReturns {

    /**
     * 买家的姓名.
     *
     * 已废弃
     */
    @JsonProperty("client_name")
    private String clientName;

    /**
     * 申请的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    @JsonProperty("product")
    private V2Product product;

    /**
     * 退款申请的标识符.
     */
    @JsonProperty("return_id")
    private Long returnId;

    /**
     * 退款申请号码.
     */
    @JsonProperty("return_number")
    private String returnNumber;

    @JsonProperty("state")
    private V2ReturnsRfbsListV2ResponseState state;
}
