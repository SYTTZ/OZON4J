package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatisticsStatisticsRequestID {

    /**
     * Уникальный идентификатор отправленного запроса.
     */
    @JsonProperty("UUID")
    private String UUID;

    /**
     * {@code true}, если запрашивается отчёт с аналитикой внешнего трафика.
     */
    @JsonProperty("vendor")
    private Boolean vendor;
}
