package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsTarifficationStep {

    @JsonProperty("min_charge")
    private MoneyMoneyCurrenttariffmincharge minCharge;

    @JsonProperty("tariff_charge")
    private MoneyMoneyCurrenttariffcharge tariffCharge;

    /**
     * 收费阶段的结束日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("tariff_deadline_at")
    private OffsetDateTime tariffDeadlineAt;

    /**
     * 折扣或加息的百分比.
     */
    @JsonProperty("tariff_rate")
    private Double tariffRate;

    /**
     * 价格的类型.
     */
    @JsonProperty("tariff_type")
    private String tariffType;
}
