package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询过器. 根据组装时间使用 {@code cutoff}或运输到货运的传输日期使用 {@code delivering_date}. 如果使用它们在一起,则会出现错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsUnfulfilledListRequestFilter {

    /**
     * 卖家需要收到订单的时间,时间开始.
     *
     * 格式： YYYY-MM-DDThh:mm:ss.mcsZ
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cutoff_from")
    private OffsetDateTime cutoffFrom;

    /**
     * 卖家需要收到订单的时间.
     *
     * 格式： YYYY-MM-DDThh:mm:ss.mcsZ
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cutoff_to")
    private OffsetDateTime cutoffTo;

    /**
     * 货物转送到货物的最低日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("delivering_date_from")
    private OffsetDateTime deliveringDateFrom;

    /**
     * 送货到货运的最大日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("delivering_date_to")
    private OffsetDateTime deliveringDateTo;

    /**
     * 通过 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("delivery_method_ids")
    private List<Long> deliveryMethodIds;

    @JsonProperty("last_changed_status_date")
    private Postingv4PostingFbsUnfulfilledListRequestFilterLastChangedStatusDate lastChangedStatusDate;

    /**
     * 交付服务标识符.可以使用 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("provider_ids")
    private List<Long> providerIds;

    /**
     * 发货状态: - {@code acceptance_in_progress} 接收; - {@code awaiting_approve} 等待确认; - {@code awaiting_packaging} 等待包装; - {@code awaiting_registration} 等待注册; - {@code awaiting_deliver} 等待发货; - {@code arbitration} 仲裁; - {@code client_arbitration} 客户仲裁; - {@code delivering} 交付; - {@code driver_pickup} 在司机那里; - {@code not_accepted} 未接受分类中心.
     */
    @JsonProperty("statuses")
    private List<String> statuses;

    /**
     * 仓库标识符.可以使用 [/v1/warehouse/list]
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
