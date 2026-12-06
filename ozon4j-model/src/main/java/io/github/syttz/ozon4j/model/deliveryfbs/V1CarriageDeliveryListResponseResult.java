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
public class V1CarriageDeliveryListResponseResult {

    /**
     * 如果选项页面可用，则为 {@code true}
     */
    @JsonProperty("assembly_list_availability")
    private Boolean assemblyListAvailability;

    /**
     * 如果我们可以创建另一个运输.，则为 {@code true}
     */
    @JsonProperty("can_create_another_carriage")
    private Boolean canCreateAnotherCarriage;

    /**
     * 运输中的货物数量.
     */
    @JsonProperty("carriage_postings_count")
    private Integer carriagePostingsCount;

    /**
     * 运输中的量子数量.
     */
    @JsonProperty("carriage_quantum_count")
    private Integer carriageQuantumCount;

    /**
     * 列表的运输.
     */
    @JsonProperty("carriages")
    private List<V1CarriageDeliveryListResponseResultCarriages> carriages;

    /**
     * 时间开始组装,时间带开始储存.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cut_in")
    private OffsetDateTime cutIn;

    /**
     * 交货方式的标识符.
     */
    @JsonProperty("delivery_method_id")
    private Long deliveryMethodId;

    /**
     * 交货方式的名称.
     */
    @JsonProperty("delivery_method_name")
    private String deliveryMethodName;

    /**
     * 交货方式的状态.
     */
    @JsonProperty("delivery_method_status")
    private String deliveryMethodStatus;

    /**
     * 运输日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("departure_date")
    private OffsetDateTime departureDate;

    /**
     * 发货地点的地址.
     */
    @JsonProperty("dropoff_address")
    private String dropoffAddress;

    /**
     * 转发点的可能性状态.
     */
    @JsonProperty("dropoff_change_availability")
    private String dropoffChangeAvailability;

    /**
     * 发货地点的标识符.
     */
    @JsonProperty("dropoff_point_id")
    private Long dropoffPointId;

    /**
     * 运输方式.
     */
    @JsonProperty("dropoff_point_type")
    private String dropoffPointType;

    /**
     * 许多问题发生在处理请求时.
     */
    @JsonProperty("errors")
    private List<V1CarriageDeliveryListResponseResultErrors> errors;

    /**
     * 如果发货地点已改变，则为 {@code true}
     */
    @JsonProperty("first_mile_changing")
    private Boolean firstMileChanging;

    /**
     * 这就是第一英里.
     */
    @JsonProperty("first_mile_type")
    private String firstMileType;

    /**
     * 认可的标志. {@code true},如果认可的认可在仓库里.
     */
    @JsonProperty("has_entrusted_acceptance")
    private Boolean hasEntrustedAcceptance;

    /**
     * 交付服务的类型.
     */
    @JsonProperty("integration_type")
    private String integrationType;

    /**
     * 如果预排的出货，则为 {@code true}
     */
    @JsonProperty("is_presort")
    private Boolean isPresort;

    /**
     * 如果库运行按rFBS的方案，则为 {@code true}
     */
    @JsonProperty("is_rfbs")
    private Boolean isRfbs;

    /**
     * 建议在当地送货时间到收购地点.
     */
    @JsonProperty("recommended_time_local")
    private String recommendedTimeLocal;

    /**
     * 推的出货时间距离UTC-0的钟带转移到分钟.
     */
    @JsonProperty("recommended_time_utc_offset_in_minutes")
    private Double recommendedTimeUtcOffsetInMinutes;

    /**
     * 需要预备出货的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("cutoff_at")
    private OffsetDateTime cutoffAt;

    /**
     * 必须收到的送货数量.
     */
    @JsonProperty("mandatory_packaged_count")
    private Integer mandatoryPackagedCount;

    /**
     * 必须收集的量子数量.
     */
    @JsonProperty("mandatory_packaged_quantum_count")
    private Integer mandatoryPackagedQuantumCount;

    /**
     * 需要收集的货物数量.
     */
    @JsonProperty("mandatory_postings_count")
    private Integer mandatoryPostingsCount;

    /**
     * 需要收集的量子数量.
     */
    @JsonProperty("mandatory_quantum_count")
    private Integer mandatoryQuantumCount;

    /**
     * 收集的不必发货数量.
     */
    @JsonProperty("optional_packaged_count")
    private Integer optionalPackagedCount;

    /**
     * 接下来的货物数量.
     */
    @JsonProperty("postings_for_another_carriage_count")
    private Integer postingsForAnotherCarriageCount;

    /**
     * 量子数量可能进入下一个运输.
     */
    @JsonProperty("quantum_for_another_carriage_count")
    private Integer quantumForAnotherCarriageCount;

    /**
     * 时间段开始在发货地点.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("timeslot_from")
    private OffsetDateTime timeslotFrom;

    /**
     * 时间段在发货地点结束.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("timeslot_to")
    private OffsetDateTime timeslotTo;

    /**
     * 链接到送货服务图标.
     */
    @JsonProperty("tpl_provider_icon_url")
    private String tplProviderIconUrl;

    /**
     * 交货服务的名称.
     */
    @JsonProperty("tpl_provider_name")
    private String tplProviderName;

    /**
     * 仓库城市.
     */
    @JsonProperty("warehouse_city")
    private String warehouseCity;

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
