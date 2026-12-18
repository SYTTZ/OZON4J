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
public class ExtstatStatisticsReportsListItem {

    /**
     * Список кампаний.
     */
    @JsonProperty("campaigns")
    private List<StatisticsReportsListItemCampaign> campaigns;

    @JsonProperty("meta")
    private ExtstatStatisticsResponse meta;

    /**
     * Название отчёта.
     */
    @JsonProperty("name")
    private String name;
}
