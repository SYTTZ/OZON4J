package io.github.syttz.ozon4j.model.financeapi;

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
public class V1GetFinanceProductsBuyoutRequest {

    /**
     * 报表的数据的日期.
     */
    @JsonProperty("date_from")
    private String dateFrom;

    /**
     * 报表的日期. 最长时间为31天.
     */
    @JsonProperty("date_to")
    private String dateTo;
}
