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
 * 查询过器. 根据 {@code cutoff}的组装时间或运送到货运的传输日期,使用过器. 如果使用它们在一起,则会出现错误.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv3GetFbsPostingUnfulfilledListRequestFilter {

    /**
     * 按时间过器,卖家需要收到订单. 期开始. 格式:YYYY-MM-DDThh:mm:ss.mcsZ. 例子: 2020-03-18T07:34:50.359Z.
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
     * 按时间过器,卖家需要收到订单. 时间结束. 格式:YYYY-MM-DDThh:mm:ss.mcsZ. 例子: 2020-03-18T07:34:50.359Z.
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
    @JsonProperty("delivery_method_id")
    private List<Long> deliveryMethodId;

    /**
     * 输入{@code true},只能得到量子发射. 默认的 {@code false},所有发射将会响应.
     */
    @JsonProperty("is_quantum")
    private Boolean isQuantum;

    @JsonProperty("last_changed_status_date")
    private V3TimeRange lastChangedStatusDate;

    /**
     * 交付服务标识符.可以使用 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("provider_id")
    private List<Long> providerId;

    /**
     * 发货状态: - {@code acceptance_in_progress} 接收, - {@code awaiting_approve} 等待确认, - {@code awaiting_packaging} 等待包装, - {@code awaiting_registration} 等待注册, - {@code awaiting_deliver} 等待发货, - {@code arbitration}   裁决, - {@code client_arbitration} 客户的交付裁决, - {@code delivering}   交付, - {@code driver_pickup}   于司机, - {@code not_accepted}  不接受分类中心.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 仓库标识符.可以使用 [/v1/warehouse/list]
     */
    @JsonProperty("warehouse_id")
    private List<Long> warehouseId;
}
