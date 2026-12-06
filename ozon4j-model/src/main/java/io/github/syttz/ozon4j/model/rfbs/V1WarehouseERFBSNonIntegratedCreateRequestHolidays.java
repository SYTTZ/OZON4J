package io.github.syttz.ozon4j.model.rfbs;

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
public class V1WarehouseERFBSNonIntegratedCreateRequestHolidays {

    /**
     * 现在是{@code YYYY-MM-DD}的日期.
     */
    @JsonProperty("day")
    private String day;

    /**
     * 周末开始时间是{@code HH:MM}.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 周末结束时间,以{@code HH:MM}格式.
     */
    @JsonProperty("to")
    private String to;
}
