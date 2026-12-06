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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsTariffication {

    @JsonProperty("current_tariff_charge")
    private MoneyMoneyCurrenttariffcharge currentTariffCharge;

    @JsonProperty("current_tariff_min_charge")
    private MoneyMoneyCurrenttariffmincharge currentTariffMinCharge;

    /**
     * 价格率.
     */
    @JsonProperty("current_tariff_rate")
    private Double currentTariffRate;

    /**
     * 价格类型 折扣或补贴.
     */
    @JsonProperty("current_tariff_type")
    private String currentTariffType;

    @JsonProperty("next_tariff_charge")
    private MoneyMoneyNexttariffcharge nextTariffCharge;

    @JsonProperty("next_tariff_min_charge")
    private MoneyMoneyNexttariffmincharge nextTariffMinCharge;

    /**
     * 根据{@code next_tariff_starts_at}参数,货物将在时间内收取收费率.
     */
    @JsonProperty("next_tariff_rate")
    private Double nextTariffRate;

    /**
     * 新关税的开始日期和时间.
     *
     * 格式： YYYY-MM-DDThh:mm:ss.mcsZ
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
     * 时间关税类型从{@code next_tariff_starts_at} 折扣或加息参数.
     */
    @JsonProperty("next_tariff_type")
    private String nextTariffType;
}
