package io.github.syttz.ozon4j.model.performance.vendor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация об отчёте.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatVendorStatisticsResponse {

    /**
     * Уникальный идентификатор отправленного запроса, с помощью которого в дальнейшем можно проверить статус выполнения запроса и скачать отчёт.
     */
    @JsonProperty("UUID")
    private String UUID;

    /**
     * Дата формирования отчёта.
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
     * Описание ошибки.
     */
    @JsonProperty("error")
    private String error;

    /**
     * Ссылка на отчёт.
     */
    @JsonProperty("link")
    private String link;

    @JsonProperty("request")
    private ExtstatVendorStatisticsRequest request;

    /**
     * Статус формирования отчёта
     *
     * 默认值：NOT_STARTED
     */
    @JsonProperty("state")
    private ExtstatVendorStatisticsResponseState state;

    /**
     * Время изменения статуса.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updatedAt")
    private OffsetDateTime updatedAt;
}
