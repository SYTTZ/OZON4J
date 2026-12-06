package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class CarriageCarriageGetResponse {

    /**
     * 收件表的类型,对FBS的销售者来说是非常重要的.
     */
    @JsonProperty("act_type")
    private String actType;

    /**
     * 如果随着可追踪的货物出货，则为 {@code true}
     */
    @JsonProperty("all_blr_traceable")
    private Boolean allBlrTraceable;

    /**
     * 如果交通上册的印花可用，则为 {@code true}
     */
    @JsonProperty("is_waybill_enabled")
    private Boolean isWaybillEnabled;

    /**
     * 如果运输属于超级经济的商品，则为 {@code true}
     */
    @JsonProperty("is_econom")
    private Boolean isEconom;

    /**
     * 运输许可证识别符的列表.
     */
    @JsonProperty("arrival_pass_ids")
    private List<Long> arrivalPassIds;

    /**
     * 运输的操作: - {@code get_shipping_list} 获取发货单; - {@code get_act_of_acceptance} 获取接收-交付证; - {@code get_waybill} 获取商品上架文件在PDF格式; - {@code set_arrival_passes}  [办理通行](#operation/carriagePassCreate).
     */
    @JsonProperty("available_actions")
    private List<String> availableActions;

    @JsonProperty("cancel_availability")
    private CarriageCarriageGetResponseCancelAvailability cancelAvailability;

    /**
     * 运输的标识符.
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 卖家的标识符.
     */
    @JsonProperty("company_id")
    private Long companyId;

    /**
     * 货物位数量.
     */
    @JsonProperty("containers_count")
    private Integer containersCount;

    /**
     * 运输的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 运输的日期.
     */
    @JsonProperty("departure_date")
    private String departureDate;

    /**
     * 这就是第一英里.
     */
    @JsonProperty("first_mile_type")
    private String firstMileType;

    /**
     * 如果有一些货物没有被运输,但需要运输.，则为 {@code true}
     */
    @JsonProperty("has_postings_for_next_carriage")
    private Boolean hasPostingsForNextCarriage;

    /**
     * 运输的类型.
     */
    @JsonProperty("integration_type")
    private String integrationType;

    /**
     * 如果你已经打印了货物站标签.，则为 {@code true}
     */
    @JsonProperty("is_container_label_printed")
    private Boolean isContainerLabelPrinted;

    /**
     * 如果部分运输，则为 {@code true}
     */
    @JsonProperty("is_partial")
    private Boolean isPartial;

    /**
     * 部分运输的顺序号码.
     */
    @JsonProperty("partial_num")
    private Long partialNum;

    /**
     * 运输重复尝试的数量.
     */
    @JsonProperty("retry_count")
    private Integer retryCount;

    /**
     * 运输状态: - {@code new}, {@code awaiting_retry}, {@code in_process}, {@code success}, {@code pending} 等待确认; - {@code error} 在运输中发现错误; - {@code received}, {@code formed}, {@code sended}, {@code completion_enqueued}, {@code completion_processing}, {@code completion_failed} 形成; - {@code completed} 完成; - {@code cancelation_enqueued}, {@code cancelation_processing}, {@code cancelation_failed} 被取消.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 供货单商的标识符.
     */
    @JsonProperty("tpl_provider_id")
    private Long tplProviderId;

    /**
     * 运输信息最后更新日期.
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
}
