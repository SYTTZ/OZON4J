package io.github.syttz.ozon4j.model.supplierapi;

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
public class V2InvoiceCreateOrUpdateV2Request {

    /**
     * 账单日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date")
    private OffsetDateTime date;

    /**
     * 商品的HS代码.
     */
    @JsonProperty("hs_codes")
    private List<V2HsCode> hsCodes;

    /**
     * 账单号码. 号码可以包含字母和数字,最大长度是50个符号.
     */
    @JsonProperty("number")
    private String number;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 按账单的价值. 分分小部分的分数是点,在点之后的两个符号.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 账单的货币: - {@code USD} 美元, - {@code EUR} 欧元, - {@code TRY} 土耳其利拉, - {@code CNY} 元, - {@code RUB} 卢布, - {@code GBP} 英. 默认值  {@code USD}.
     */
    @JsonProperty("price_currency")
    private String priceCurrency;

    /**
     * 链接到账单. 为了创建链接,使用 [v1/invoice/file/upload](#operation/invoice_upload) 方法.
     */
    @JsonProperty("url")
    private String url;
}
