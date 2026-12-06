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
public class WarehouseFbsPickUpHistoryListResponseHistoryEntity {

    /**
     * 发货日期是{@code YYYY-MM-DD}格式.
     */
    @JsonProperty("planned_date")
    private String plannedDate;

    /**
     * 发货状态: - {@code courier_called} 卖家自动调用快递员; - {@code courier_cancelled} 卖家取消快递员; - {@code courier_assigned}  Ozon自动指定快递员; - {@code courier_not_assigned} 快递员未指定.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 货物更新日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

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

    /**
     * 如果预计出货，则为 {@code true}
     */
    @JsonProperty("was_planned")
    private Boolean wasPlanned;
}
