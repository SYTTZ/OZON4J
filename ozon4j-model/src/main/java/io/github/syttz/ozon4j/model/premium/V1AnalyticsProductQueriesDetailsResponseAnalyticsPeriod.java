package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分析师形成的时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AnalyticsProductQueriesDetailsResponseAnalyticsPeriod {

    /**
     * 分析开始形成的日期.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 分析的形成结束日期.
     */
    @JsonProperty("date_to")
    private String dateTo;
}
