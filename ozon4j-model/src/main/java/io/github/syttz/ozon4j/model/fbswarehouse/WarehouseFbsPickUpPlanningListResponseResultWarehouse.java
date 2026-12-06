package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseFbsPickUpPlanningListResponseResultWarehouse {

    /**
     * 如果可以改变调用快递员的计划方式，则为 {@code true}
     */
    @JsonProperty("can_modify_pickup_plan")
    private Boolean canModifyPickupPlan;

    /**
     * 如果有出货的发货，则为 {@code true}
     */
    @JsonProperty("has_postings_to_be_planned")
    private Boolean hasPostingsToBePlanned;

    /**
     * 如果计划由快递员发货，则为 {@code true}
     */
    @JsonProperty("is_pickup_planned")
    private Boolean isPickupPlanned;

    /**
     * 快递员的出发计划的结尾日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("last_pickup_plan_date_at")
    private OffsetDateTime lastPickupPlanDateAt;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
