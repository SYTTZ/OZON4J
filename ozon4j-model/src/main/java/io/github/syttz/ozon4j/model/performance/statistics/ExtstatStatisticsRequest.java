package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Структура исходного запроса.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatStatisticsRequest {

    /**
     * Список идентификаторов кампаний, для которых необходимо подготовить отчёт.
     */
    @JsonProperty("campaigns")
    private List<Long> campaigns;

    /**
     * Начальная дата периода отчёта в формате RFC 3339.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("from")
    private OffsetDateTime from;

    /**
     * Конечная дата периода отчёта в формате RFC 3339.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("to")
    private OffsetDateTime to;

    /**
     * Начальная дата периода отчёта в формате ГГГГ-ММ-ДД. Например: {@code 2019-02-10}.
     */
    @JsonProperty("dateFrom")
    private String dateFrom;

    /**
     * Конечная дата периода отчёта в формате ГГГГ-ММ-ДД. Например: {@code 2019-02-10}.
     */
    @JsonProperty("dateTo")
    private String dateTo;

    @JsonProperty("groupBy")
    private ExtstatGroupBy groupBy;
}
