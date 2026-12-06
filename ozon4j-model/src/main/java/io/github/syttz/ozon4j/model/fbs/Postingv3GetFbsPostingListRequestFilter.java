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
public class Postingv3GetFbsPostingListRequestFilter {

    /**
     * 通过 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("delivery_method_id")
    private List<Long> deliveryMethodId;

    /**
     * 发货处理过程: - {@code ozon} 通过Ozon的力量运送; - {@code aggregator} 通过外部服务运送,Ozon注册订单; - {@code non_integrated} 通过卖家的力量运送; - {@code 3pl_tracking} 通过外部服务运送,卖家注册订单; - {@code hybrid} 混合集成; - {@code hybrid_aggregator} 通过外部服务运送,Ozon注册订单; - {@code hybrid_non_integrated} 通过卖家的力量运送; - {@code hybrid_3pl_tracking} 通过外部服务运送,销售订单; - ZZX108XX 通过商店合作伙伴注册.
     */
    @JsonProperty("integration_type_flow")
    private List<String> integrationTypeFlow;

    /**
     * 如果追踪的商品，则为 {@code true}
     */
    @JsonProperty("is_blr_traceable")
    private Boolean isBlrTraceable;

    /**
     * 输入{@code true},只能得到量子发射. 默认的 {@code false},所有发射将会响应.
     */
    @JsonProperty("is_quantum")
    private Boolean isQuantum;

    /**
     * 订单的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 交付服务标识符.可以使用 [/v1/delivery-method/list](#operation/WarehouseAPI_DeliveryMethodList) 获取.
     */
    @JsonProperty("provider_id")
    private List<Long> providerId;

    /**
     * 时间开始日期,需要获得发送列表.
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
     * 时间结束日期,需要获得发送列表.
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
     * 发货状态: - {@code awaiting_registration} - ZX111XZZ 没有在分类中心接受, - - ZX112XZZ 由卖家发送.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 仓库标识符.可以使用 [/v1/warehouse/list]
     */
    @JsonProperty("warehouse_id")
    private List<Long> warehouseId;

    @JsonProperty("last_changed_status_date")
    private PostinglistV3status lastChangedStatusDate;
}
