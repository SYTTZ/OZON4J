package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class CarriageDeliveryListV2ResponseDeliveryMethod {

    /**
     * 货物数量在所有货物中.
     */
    @JsonProperty("carriage_postings_count")
    private Integer carriagePostingsCount;

    /**
     * 列出了货物.
     */
    @JsonProperty("carriages")
    private List<DeliveryMethodCarriage> carriages;

    /**
     * 时间开始组装,时间带开始储存.
     */
    @JsonProperty("cut_in")
    private String cutIn;

    /**
     * 需要预备出货的日期和时间.
     */
    @JsonProperty("cutoff_at")
    private String cutoffAt;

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
     */
    @JsonProperty("departure_date")
    private String departureDate;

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
     * 查询过程中出现的错误列表.
     */
    @JsonProperty("errors")
    private List<DeliveryMethodError> errors;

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
     * 如果仓库上有可信接收器，则为 {@code true}
     */
    @JsonProperty("has_entrusted_acceptance")
    private Boolean hasEntrustedAcceptance;

    /**
     * 交付服务的类型.
     */
    @JsonProperty("integration_type")
    private String integrationType;

    /**
     * 如果运输不必，则为 {@code true}
     */
    @JsonProperty("is_optional_carriage")
    private Boolean isOptionalCarriage;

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
     * 收藏的强制发货量.
     */
    @JsonProperty("mandatory_packaged_count")
    private Integer mandatoryPackagedCount;

    /**
     * 需要收集的货物数量.
     */
    @JsonProperty("mandatory_postings_count")
    private Integer mandatoryPostingsCount;

    /**
     * 收集的非必需发送量.
     */
    @JsonProperty("optional_packaged_count")
    private Integer optionalPackagedCount;

    /**
     * 建议在当地送货时间到收购地点.
     */
    @JsonProperty("recommended_time_local")
    private String recommendedTimeLocal;

    /**
     * 推的出货时间距离UTC-0的钟带转移到分钟.
     */
    @JsonProperty("recommended_time_utc_offset_in_minutes")
    private Integer recommendedTimeUtcOffsetInMinutes;

    /**
     * 时间段开始在发货地点.
     */
    @JsonProperty("timeslot_from")
    private String timeslotFrom;

    /**
     * 时间段在发货地点结束.
     */
    @JsonProperty("timeslot_to")
    private String timeslotTo;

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
