package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 仓库工作时间表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1WarehouseERFBSAggregatorCreateRequestTimetableWarehouse {

    /**
     * 仓库的日期.
     */
    @JsonProperty("holidays")
    private List<V1WarehouseERFBSAggregatorCreateRequestHolidays> holidays;

    /**
     * 仓库工作日.
     */
    @JsonProperty("working_days")
    private List<V1WarehouseERFBSAggregatorCreateRequestWorkingDays> workingDays;
}
