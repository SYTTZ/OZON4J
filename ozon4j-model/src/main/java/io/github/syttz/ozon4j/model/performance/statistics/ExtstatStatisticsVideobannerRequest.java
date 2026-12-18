package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class ExtstatStatisticsVideobannerRequest {

    /**
     * Список идентификаторов кампаний, для которых необходимо подготовить отчёт.
     */
    @JsonProperty("campaigns")
    private List<Long> campaigns;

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
