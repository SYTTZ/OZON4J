package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 现在我们要去哪里?
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseFirstMileType {

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("dropoff_point_id")
    private String dropoffPointId;

    /**
     * 时间插槽的标识符.
     */
    @JsonProperty("dropoff_timeslot_id")
    private Long dropoffTimeslotId;

    /**
     * 预示库设置正在更新.
     */
    @JsonProperty("first_mile_is_changing")
    private Boolean firstMileIsChanging;

    /**
     * 第一英里型号是{@code DropOff}或{@code Pickup}.
     */
    @JsonProperty("first_mile_type")
    private WarehouseFirstMileTypeFirstmiletype firstMileType;
}
