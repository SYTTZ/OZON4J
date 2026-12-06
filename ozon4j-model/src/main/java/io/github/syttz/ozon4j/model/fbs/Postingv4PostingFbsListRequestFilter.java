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
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Postingv4PostingFbsListRequestFilter {

    /**
     * 通过 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("delivery_method_ids")
    private List<Long> deliveryMethodIds;

    /**
     * 发货处理过程: - {@code ozon} 通过Ozon的力量运送; - {@code aggregator} 通过外部服务运送,Ozon注册订单; - {@code non_integrated} 通过卖家的力量运送; - {@code 3pl_tracking} 通过外部服务运送,卖家注册订单; - {@code hybrid} 混合集成; - {@code hybrid_aggregator} 通过外部服务运送,Ozon注册订单; - {@code hybrid_non_integrated} 通过卖家的力量运送; - {@code hybrid_3pl_tracking} 通过外部服务运送,销售订单; - ZZX108XX 通过商店合作伙伴注册.
     */
    @JsonProperty("integration_type_flow")
    private List<String> integrationTypeFlow;

    /**
     * 如果监测的商品，则为 {@code true}
     */
    @JsonProperty("is_blr_traceable")
    private Boolean isBlrTraceable;

    @JsonProperty("last_changed_status_date")
    private Postingv4PostingFbsListRequestFilterLastChangedStatusDate lastChangedStatusDate;

    /**
     * 订单的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 订单号码,包括货物.
     */
    @JsonProperty("order_numbers")
    private List<String> orderNumbers;

    /**
     * 交付服务标识符.可以使用 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("provider_ids")
    private List<Long> providerIds;

    /**
     * 需要获得发货清单的期开始日期.
     *
     * 格式： YYYY-MM-DDThh:mm:ssZ
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("since")
    private OffsetDateTime since;

    /**
     * 发货状态: - {@code awaiting_registration}   等待注册; - {@code acceptance_in_progress}   接收; - {@code awaiting_approve}   等待确认; - {@code awaiting_packaging}  等待包装; - {@code awaiting_deliver}  等待发货; - {@code arbitration}  裁判; - {@code client_arbitration}  客户交付的裁判; - {@code delivering}  送货; - {@code driver_pickup}   送货; - {@code delivered}  送货; - {@code cancelled}   取消; - ZX111XZZ 没有在分类中心接受; - - ZX112XZZ 由卖家发送.
     */
    @JsonProperty("statuses")
    private List<String> statuses;

    /**
     * 需要收到发货清单的期末日期.
     *
     * 格式： YYYY-MM-DDThh:mm:ssZ
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("to")
    private OffsetDateTime to;

    /**
     * 仓库标识符.可以使用 [/v1/warehouse/list]
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
