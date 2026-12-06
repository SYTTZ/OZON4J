package io.github.syttz.ozon4j.model.carriageapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class Carriagev1CarriageContainerListRequestFilter {

    /**
     * 货物位置类型: - {@code box} 盒; - {@code pallet} 托盘.
     */
    @JsonProperty("cargo_type")
    private String cargoType;

    /**
     * 货物站的创建时期开始日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_from")
    private OffsetDateTime createdFrom;

    /**
     * 货物站的建立期结束日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_to")
    private OffsetDateTime createdTo;

    /**
     * 货物位置分类类型: - {@code sort} 分类; - {@code non-sort} 不分类.
     */
    @JsonProperty("sort_type")
    private String sortType;

    /**
     * 货物站的状态: - {@code new}  创建,但未确认; - {@code formed}  确认; - {@code acceptance_in_progress} 开始收到中央货物站; - {@code cancelled} 因未运送或被卖家取消而解散; - {@code finished}  在中央货物站解散; - {@code approve_enqueued} 系统设置了任务确认货物站的组成; - {@code approve_in_process} 在过程中确认货物站的组成; - {@code approved}  货物位组成确认; - {@code approve_failed}  无法确认货物位组成,它仍然是空的; - {@code added}  加入到托盘上; - {@code cancellation_enqueded} 系统设置了取消货物位的任务.
     */
    @JsonProperty("statuses")
    private List<String> statuses;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
