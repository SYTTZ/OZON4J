package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsCreateVoucherRequest {

    /**
     * 如果预算过去了,股票就会停下来.
     */
    @JsonProperty("budget")
    private Long budget;

    /**
     * 活动结束日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_end")
    private OffsetDateTime dateEnd;

    /**
     * 活动开始日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_start")
    private OffsetDateTime dateStart;

    @JsonProperty("discount_type")
    private V1SellerActionsCreateVoucherRequestDiscountTypeEnum discountType;

    /**
     * 价格的比例.
     */
    @JsonProperty("discount_value")
    private Double discountValue;

    /**
     * 股票的名称.
     *
     * 长度：至少 1 个字符。
     *
     * 长度：最多 256 个字符。
     */
    @JsonProperty("title")
    private String title;

    /**
     * 具有促销代码的用户标识符.
     *
     * 取值范围：最大值 50。
     */
    @JsonProperty("user_ids")
    private List<Long> userIds;

    @JsonProperty("voucher_parameters")
    private V1SellerActionsCreateVoucherRequestVoucherParameter voucherParameters;
}
