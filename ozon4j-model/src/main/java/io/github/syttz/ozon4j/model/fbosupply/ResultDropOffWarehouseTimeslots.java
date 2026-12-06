package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 仓库时间段.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultDropOffWarehouseTimeslots {

    /**
     * 现在是仓库的时钟.
     */
    @JsonProperty("current_time_in_timezone")
    private String currentTimeInTimezone;

    /**
     * 时间分别是日期.
     */
    @JsonProperty("days")
    private List<DropOffWarehouseTimeslotsDay> days;

    /**
     * 储备区的钟带.
     */
    @JsonProperty("warehouse_timezone")
    private String warehouseTimezone;
}
