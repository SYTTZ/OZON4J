package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于货物收费的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3FbsTariffication {

    /**
     * 现在的价格率.
     */
    @JsonProperty("current_tariff_rate")
    private Double currentTariffRate;

    /**
     * 现在的价格类型是折扣或补贴.
     */
    @JsonProperty("current_tariff_type")
    private String currentTariffType;

    /**
     * 现金额或额外的折扣.
     */
    @JsonProperty("current_tariff_charge")
    private String currentTariffCharge;

    /**
     * 货币是金额的货币.
     */
    @JsonProperty("current_tariff_charge_currency_code")
    private String currentTariffChargeCurrencyCode;

    /**
     * 通过{@code next_tariff_starts_at}参数所示时间的发货费率.
     */
    @JsonProperty("next_tariff_rate")
    private Double nextTariffRate;

    /**
     * 通过{@code next_tariff_starts_at}参数中表示的折扣或加价时间,将收取收费的关税类型.
     */
    @JsonProperty("next_tariff_type")
    private String nextTariffType;

    /**
     * 在下一步的价格上,你会获得的折扣或补贴.
     */
    @JsonProperty("next_tariff_charge")
    private String nextTariffCharge;

    /**
     * 时间和日期:{@code YYYY-MM-DDThh:mm:ss.mcsZ}. 模式:{@code 2023-11-13T08:05:57.657Z}.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("next_tariff_starts_at")
    private OffsetDateTime nextTariffStartsAt;

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("next_tariff_charge_currency_code")
    private String nextTariffChargeCurrencyCode;
}
