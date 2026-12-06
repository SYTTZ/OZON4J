package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class Postingv4PostingFbsUnfulfilledListResponsePostings {

    @JsonProperty("addressee")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsAddressee addressee;

    @JsonProperty("analytics_data")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsAnalyticsData analyticsData;

    /**
     * 关于发送的可用行动和信息: - {@code arbitration} 打开争议; - {@code awaiting_delivery} 转换为状态 等着发货; - {@code can_create_chat} 开始与买方聊天; - {@code cancel} 取消发货; - {@code click_track_number} 通过特雷克号查看个人办公室的状态变化的历史; - {@code customer_phone_available} 买方的电话; - {@code has_weight_products} 发货中重量商品; - {@code hide_region_and_city} 隐藏买方的地区和城市在报表中; - {@code invoice_get} 从账单-фактура中获取信息; - {@code invoice_send} 创建账单-фактура; - {@code invoice_update} 编辑账单-фактура; - {@code label_download_big} 下载大标签; - {@code label_download_small} 下载小标签; - {@code label_download} 下载这个标签; - {@code non_int_delivered} 转换到状态   条例已交付; - {@code non_int_delivering} 转换为  交付; - {@code non_int_last_mile} 转换为  路上快递; - {@code product_cancel} 取消部分货物在发货; - {@code set_cutoff} 使用 [/v1/posting/cutoff/set]方式指定发货日期,不迟于 {@code shipment_date}参数中的日期; - {@code set_timeslot} 更改向买方的发货时间; - {@code set_track_number} 指定或更改行驶号码; - {@code ship_async_in_process} 发货收集; - {@code ship_async_retry} 收集发货后再次组装; - {@code ship_async} 收集发货; - {@code ship_with_additional_info} 填写附加信息方法 [/v6/fbs/posting/product/exemplar/set](https://docs.ozon.ru/api/seller/#operation/PostingAPI_FbsPostingProductExemplarSetV6); - {@code ship} 收集发货; - {@code update_cis} 更改附加信息; - {@code edit_seal_number} 更改发货的货物号; -,请给出货物封印号码.
     */
    @JsonProperty("available_actions")
    private List<String> availableActions;

    @JsonProperty("barcodes")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsBarcodes barcodes;

    @JsonProperty("cancellation")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsCancellation cancellation;

    @JsonProperty("customer")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsCustomer customer;

    @JsonProperty("container")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsContainer container;

    /**
     * 货物位置分类类型: - {@code SORT} 分类; - {@code NON-SORT} 不分类.
     */
    @JsonProperty("container_sort_type")
    private String containerSortType;

    /**
     * 发货到货运的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("delivering_date")
    private OffsetDateTime deliveringDate;

    @JsonProperty("delivery_method")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsDeliveryMethod deliveryMethod;

    /**
     * 交货方案: - {@code SDS} 统一的 SKU标识符; - {@code FBO} 从Ozon仓库出售的商品标识符; - {@code FBS} 从FBS仓库出售的商品标识符; - {@code Crossborder} 从国外出售的商品标识符.
     */
    @JsonProperty("delivery_schema")
    private String deliverySchema;

    /**
     * 目的地标识符.
     */
    @JsonProperty("destination_place_id")
    private Long destinationPlaceId;

    /**
     * 目的地名称.
     */
    @JsonProperty("destination_place_name")
    private String destinationPlaceName;

    @JsonProperty("external_order")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsExternalOrder externalOrder;

    @JsonProperty("financial_data")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialData financialData;

    /**
     * 发货开始处理的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("in_process_at")
    private OffsetDateTime inProcessAt;

    /**
     * 发货处理过程: - {@code ozon} 通过Ozon的力量运送; - {@code aggregator} 通过外部服务运送,Ozon注册订单; - {@code non_integrated} 通过卖家的力量运送; - {@code 3pl_tracking} 通过外部服务运送,卖家注册订单; - {@code hybrid} 混合集成; - {@code hybrid_aggregator} 通过外部服务运送,Ozon注册订单; - {@code hybrid_non_integrated} 通过卖家的力量运送; - {@code hybrid_3pl_tracking} 通过外部服务运送,销售订单; - ZZX108XX 通过商店合作伙伴注册.
     */
    @JsonProperty("integration_type_flow")
    private String integrationTypeFlow;

    /**
     * 如果货物以自动从商店方式运送，则为 {@code true}
     */
    @JsonProperty("is_click_and_collect")
    private Boolean isClickAndCollect;

    /**
     * 如果快速运送 Ozon Express，则为 {@code true}
     */
    @JsonProperty("is_express")
    private Boolean isExpress;

    /**
     * 标志是货物有多盒子的商品,需要传递箱数: - {@code true} 在装配之前通过 [/v3/posting/multiboxqty/set]#operation/PostingAPI_PostingMultiBoxQtySetV3). - {@code false} 货物被收集,并表示在 {@code multi_box_qty} 参数中有多盒子的商品或货物没有多盒子的商品.
     */
    @JsonProperty("is_multibox")
    private Boolean isMultibox;

    /**
     * 如果转的商品，则为 {@code true}
     */
    @JsonProperty("is_presortable")
    private Boolean isPresortable;

    @JsonProperty("legal_info")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsLegalInfo legalInfo;

    /**
     * 包装货物的盒子数量.
     */
    @JsonProperty("multi_box_qty")
    private Integer multiBoxQty;

    @JsonProperty("optional")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsOptional optional;

    /**
     * 发货的订单标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 货物的订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 由于分开了,而已出现的家长发送号码.
     */
    @JsonProperty("parent_posting_number")
    private String parentPostingNumber;

    /**
     * 快递代码成功验证的日期和时间. 通过 [/v1/posting/fbs/pick-up-code/verify]查看快递代码.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("pickup_code_verified_at")
    private OffsetDateTime pickupCodeVerifiedAt;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 货物清单正在发货.
     */
    @JsonProperty("products")
    private List<Postingv4PostingFbsUnfulfilledListResponsePostingsProducts> products;

    /**
     * 装卸工作服务代码: - {@code lift} 升降机; - {@code stairs} 升降机; - {@code none} 买家拒绝服务,不需要提升货物; - {@code delivery_default} 送货包括价格,根据报价条件需要把货物送到楼层.
     */
    @JsonProperty("prr_option")
    private String prrOption;

    /**
     * 货物经济体的标识符.
     */
    @JsonProperty("quantum_id")
    private Long quantumId;

    /**
     * 如果需要填写可追踪属性，则为 {@code true}
     */
    @JsonProperty("require_blr_traceable_attrs")
    private Boolean requireBlrTraceableAttrs;

    @JsonProperty("requirements")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsRequirements requirements;

    /**
     * 产品的ScanIt条码.
     */
    @JsonProperty("scanit")
    private String scanit;

    /**
     * 收货时间和日期. 收货时间是指建议的. 收货时间是指建议的.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("shipment_date")
    private OffsetDateTime shipmentDate;

    /**
     * 发货日期和时间,没有延迟.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("shipment_date_without_delay")
    private OffsetDateTime shipmentDateWithoutDelay;

    @JsonProperty("sorting_center")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsSortingCenter sortingCenter;

    /**
     * 发货状态: - {@code acceptance_in_progress} 接收; - {@code arbitration} 仲裁; - {@code awaiting_approve} 等待确认; - {@code awaiting_deliver} 等待发货; - {@code awaiting_packaging} 等待包装; - {@code awaiting_registration} 等待注册; - {@code awaiting_verification} 创建; - {@code cancelled} 取消; - {@code cancelled_from_split_pending} 取消由于发货分离; - {@code client_arbitration} 客户仲裁送货; - {@code delivering} 送货; - 车手的{@code driver_pickup} ; - 车主在分类中心没有接受{@code not_accepted}.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 发送的状态: - {@code posting_acceptance_in_progress}接收; - {@code posting_in_arbitration}   裁判; - {@code posting_created}  创建; - {@code posting_in_carriage}  在运输中; - {@code posting_not_in_carriage}  没有加入运输中; - {@code posting_registered}  已注册; - {@code posting_transferring_to_delivery}  如果 {@code status=awaiting_deliver}  转发; - {@code posting_awaiting_passport_data}  期望护照数据; - {@code posting_created}  创建; - {@code posting_awaiting_registration}   期望注册; - {@code posting_registration_error}  报名; - {@code posting_transferring_to_delivery},如果 {@code status=awaiting_registration} 被送给快递员; - {@code posting_split_pending} 创建; - {@code posting_canceled} 取消; - {@code posting_in_client_arbitration} 客户交付仲裁; - {@code posting_delivered} 送到; - {@code posting_received} 收到; - {@code posting_conditionally_delivered} 条款送到; - {@code posting_in_courier_service} 快递员在路上; - {@code posting_in_pickup_point} 在交付点; - {@code posting_on_way_to_city} 在路上到您的城市; - {@code posting_on_way_to_pickup_point} 在交付点; - {@code posting_returned_to_warehouse} 被送回仓库; - {@code posting_transferred_to_courier_service} 被送到交货服务; - {@code posting_driver_pick_up} 在司机那里; - {@code posting_not_in_sort_center} 未在分类中心接受; - {@code ship_failed} 组装未成功.
     */
    @JsonProperty("substatus")
    private String substatus;

    @JsonProperty("tariffication")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsTariffication tariffication;

    /**
     * 价格的阶段.
     */
    @JsonProperty("tariffication_steps")
    private List<Postingv4PostingFbsUnfulfilledListResponsePostingsTarifficationStep> tarifficationSteps;

    /**
     * 交付服务的集成类型: - {@code ozon}  Ozon 服务的交付; - {@code 3pl_tracking}  集成服务的交付; - {@code non_integrated}  外交服务的交付; - {@code aggregator}  通过 Ozon 合作伙伴交付的交付; - {@code hybryd}  俄罗斯邮政的交付方案.
     */
    @JsonProperty("tpl_integration_type")
    private String tplIntegrationType;

    /**
     * 发货单号.
     */
    @JsonProperty("tracking_number")
    private String trackingNumber;

    /**
     * 商品的量重.
     */
    @JsonProperty("volume_weight")
    private Double volumeWeight;
}
