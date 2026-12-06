package io.github.syttz.ozon4j.model.orderdirect;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpAvailableTimeslotListResponse {

    /**
     * 时间插槽的原因: - {@code EMPTY_TIMESLOTS_REASON_UNSPECIFIED} 未确定; - {@code LOGISTICS_UNKNOWN} 物流方面未知错误; - {@code NO_ROUTE} 没有路线; - {@code NO_ROUTE_SCHEDULES} 路线上没有时间表; - {@code NO_LOGISTICS_CAPACITY} 路线上没有足够的可用插槽; - {@code SCHEDULE_UNKNOWN} 时间表方面未知错误; - {@code NOT_ENOUGH_CAPACITY} 仓库上没有足够的可用插槽; - {@code NOT_ENOUGH_TRUCKS}  没有足够的机场; - 储备上没有设置{@code LIMITS_NOT_AVAILABLE}  限额; - 储备上没有预订{@code CROSS_DOCK_RESERVE_MISSING}  交叉码头储备; - 储备时间表不到.
     */
    @JsonProperty("reasons")
    private List<V1FbpAvailableTimeslotListResponseEmptyTimeslotsReason> reasons;

    /**
     * 时间段的清单.
     */
    @JsonProperty("timeslots")
    private List<Fbpv1Timeslot> timeslots;

    /**
     * 卖家的仓库钟带.
     */
    @JsonProperty("warehouse_timezone_name")
    private String warehouseTimezoneName;
}
