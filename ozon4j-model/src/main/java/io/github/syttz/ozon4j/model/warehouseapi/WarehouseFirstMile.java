package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 距离我们有三英里.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseFirstMile {

    /**
     * 停机点的标识符.
     */
    @JsonProperty("dropoff_point_id")
    private String dropoffPointId;

    /**
     * 预示库设置正在更新.
     */
    @JsonProperty("first_mile_is_changing")
    private Boolean firstMileIsChanging;

    /**
     * 时间开始时刻.
     */
    @JsonProperty("timeslot_from")
    private String timeslotFrom;

    /**
     * 时间段的标识符.
     */
    @JsonProperty("timeslot_id")
    private Long timeslotId;

    /**
     * 时间结束.
     */
    @JsonProperty("timeslot_to")
    private String timeslotTo;

    @JsonProperty("type")
    private FirstMileTypeEnum type;
}
