package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtstatisticsSearchPromoProductsSKUStatisticsRequest {

    /**
     * Список идентификаторов кампаний.
     */
    @JsonProperty("campaignIds")
    private List<Long> campaignIds;

    /**
     * Дата начала периода статистики, не раньше предыдущего дня.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("dateFrom")
    private String dateFrom;

    /**
     * Дата окончания периода статистики.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("dateTo")
    private String dateTo;
}
