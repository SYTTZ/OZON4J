package io.github.syttz.ozon4j.model.fbosupply;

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
public class WarehouseWorkingDay {

    @JsonProperty("day")
    private WarehouseWorkingDayDayEnum day;

    /**
     * 时间开始工作.
     */
    @JsonProperty("time_from_local")
    private String timeFromLocal;

    /**
     * 工作结束时间.
     */
    @JsonProperty("time_to_local")
    private String timeToLocal;
}
