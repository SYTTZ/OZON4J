package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderListRequestFilter {

    /**
     * 发货地点的标识符.
     */
    @JsonProperty("dropoff_warehouse_ids")
    private List<Long> dropoffWarehouseIds;

    /**
     * 交付申请号码.
     *
     * 长度：至少 3 个字符。
     */
    @JsonProperty("order_number_search")
    private String orderNumberSearch;

    /**
     * 交付状态: - {@code DATA_FILLING} 填写数据; - {@code READY_TO_SUPPLY} 准备出货; - {@code ACCEPTED_AT_SUPPLY_WAREHOUSE} 在出货地点接受; - {@code IN_TRANSIT} 在路上; - {@code ACCEPTANCE_AT_STORAGE_WAREHOUSE} 在仓库里接收; - {@code REPORTS_CONFIRMATION_AWAITING} 达成协议; - {@code REPORT_REJECTED} 争议; - {@code COMPLETED} 完成; - {@code REJECTED_AT_SUPPLY_WAREHOUSE} 被拒绝接收; - {@code CANCELLED} 被取消; - {@code OVERDUE} 被推迟.
     */
    @JsonProperty("states")
    private List<SupplyOrderListRequestFilterStateEnum> states;

    @JsonProperty("timeslot_from_range")
    private FilterTimeslotFromRange timeslotFromRange;
}
