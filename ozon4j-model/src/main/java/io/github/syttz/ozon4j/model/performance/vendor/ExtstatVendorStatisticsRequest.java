package io.github.syttz.ozon4j.model.performance.vendor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Метод, с помощью которого запросили формирование отчёта.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatVendorStatisticsRequest {

    /**
     * Начало отчётного периода.
     */
    @JsonProperty("dateFrom")
    private String dateFrom;

    /**
     * Конец отчётного периода.
     */
    @JsonProperty("dateTo")
    private String dateTo;

    /**
     * Тип отчёта
     */
    @JsonProperty("type")
    private ExtstatVendorStatisticsRequestType type;
}
