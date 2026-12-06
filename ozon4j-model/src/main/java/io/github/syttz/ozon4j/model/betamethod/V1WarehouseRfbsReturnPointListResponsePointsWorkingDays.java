package io.github.syttz.ozon4j.model.betamethod;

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
public class V1WarehouseRfbsReturnPointListResponsePointsWorkingDays {

    /**
     * 工作日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date")
    private String date;

    @JsonProperty("day")
    private V1WarehouseRfbsReturnPointListResponsePointsWorkingDaysDayEnum day;

    /**
     * 时间开始工作.
     *
     * 格式： HH:MM
     */
    @JsonProperty("from")
    private String from;

    /**
     * 工作日结束时间.
     *
     * 格式： HH:MM
     */
    @JsonProperty("to")
    private String to;
}
