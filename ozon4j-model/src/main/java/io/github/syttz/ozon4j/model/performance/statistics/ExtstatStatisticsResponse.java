package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация о запросе.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatStatisticsResponse {

    /**
     * Уникальный идентификатор запроса, для которого производилась проверка.
     */
    @JsonProperty("UUID")
    private String UUID;

    @JsonProperty("state")
    private ExtstatStatisticsRequestState state;

    /**
     * Дата и время получения запроса сервером, часовой пояс UTC.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("createdAt")
    private OffsetDateTime createdAt;

    /**
     * Дата и время последнего обновления состояния запроса, часовой пояс UTC.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updatedAt")
    private OffsetDateTime updatedAt;

    @JsonProperty("request")
    private ExtstatStatisticsRequest request;

    /**
     * Краткое описание возникшей ошибки.
     */
    @JsonProperty("error")
    private String error;

    /**
     * Относительная ссылка на отчёт в формате CSV.
     */
    @JsonProperty("link")
    private String link;

    /**
     * Тип запрашиваемого отчёта
     *
     * 默认值：STATS
     */
    @JsonProperty("kind")
    private ExtstatStatisticsResponseKind kind;
}
