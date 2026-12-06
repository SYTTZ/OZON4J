package io.github.syttz.ozon4j.model.sellerrating;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListFBSRatingIndexPostingsV1ResponseError {

    /**
     * 处理成本的百分比与发货成本.
     */
    @JsonProperty("charge_percent")
    private Double chargePercent;

    /**
     * 处理错误的成本.
     */
    @JsonProperty("charge_price")
    private Double chargePrice;

    /**
     * 错误处理价值货币代码: - {@code RUB} 俄罗斯卢布, - {@code BYN} 白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("charge_price_currency_code")
    private String chargePriceCurrencyCode;

    /**
     * 交货模式: - {@code FBS}, - {@code rFBS}, - {@code erFBS}.
     */
    @JsonProperty("delivery_schema")
    private String deliverySchema;

    /**
     * 错误发生的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("error_at")
    private OffsetDateTime errorAt;

    /**
     * 如果发送的优惠地位，则为 {@code true}
     */
    @JsonProperty("has_grace_status")
    private Boolean hasGraceStatus;

    /**
     * 错误指数的含义.
     */
    @JsonProperty("index")
    private Double index;

    @JsonProperty("posting_error_type")
    private PostingErrorTypeEnum postingErrorType;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物在发货时的价格.
     */
    @JsonProperty("product_price")
    private Double productPrice;

    /**
     * 货物价值货币代码: - {@code RUB} 俄罗斯卢布, - {@code BYN} 白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("product_price_currency_code")
    private String productPriceCurrencyCode;
}
