package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterPeriod {

    /**
     * 时间开始.
     *
     * 日期格式：{@code yyyy-MM-dd}，例如 {@code 2026-01-15}。
     *
     * 构造：{@code LocalDate.of(2026, 1, 15)} 或 {@code LocalDate.parse("2026-01-15")}
     */
    @JsonProperty("from")
    private LocalDate from;

    /**
     * 时间结束.
     *
     * 日期格式：{@code yyyy-MM-dd}，例如 {@code 2026-01-15}。
     *
     * 构造：{@code LocalDate.of(2026, 1, 15)} 或 {@code LocalDate.parse("2026-01-15")}
     */
    @JsonProperty("to")
    private LocalDate to;
}
