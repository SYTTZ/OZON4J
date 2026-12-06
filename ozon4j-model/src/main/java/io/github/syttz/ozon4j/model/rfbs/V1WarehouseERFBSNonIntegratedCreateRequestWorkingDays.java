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
public class V1WarehouseERFBSNonIntegratedCreateRequestWorkingDays {

    @JsonProperty("day")
    private V1WarehouseERFBSNonIntegratedCreateRequestWorkingDaysDayEnum day;

    /**
     * 工作日开始时间是{@code HH:MM}格式.
     */
    @JsonProperty("from")
    private String from;

    /**
     * 工作日结束时间,以{@code HH:MM}格式.
     */
    @JsonProperty("to")
    private String to;
}
