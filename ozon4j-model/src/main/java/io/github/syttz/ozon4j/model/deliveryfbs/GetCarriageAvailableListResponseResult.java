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
public class GetCarriageAvailableListResponseResult {

    /**
     * 运输的标识符 (也是文件形成任务的号码).
     */
    @JsonProperty("carriage_id")
    private Long carriageId;

    /**
     * 运输中的货物数量.
     */
    @JsonProperty("carriage_postings_count")
    private Integer carriagePostingsCount;

    /**
     * 要求的运输方式的运输状态和运输日期.
     */
    @JsonProperty("carriage_status")
    private String carriageStatus;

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
     * 这是一份错误的列表.
     */
    @JsonProperty("errors")
    private List<ResultError> errors;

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
     * 需要收集的货物数量.
     */
    @JsonProperty("mandatory_postings_count")
    private Integer mandatoryPostingsCount;

    /**
     * 收到的货物数量.
     */
    @JsonProperty("mandatory_packaged_count")
    private Integer mandatoryPackagedCount;

    /**
     * 推的当地发货时间.
     */
    @JsonProperty("recommended_time_local")
    private String recommendedTimeLocal;

    /**
     * 推的出货时间距离UTC-0的钟带转移到分钟.
     */
    @JsonProperty("recommended_time_utc_offset_in_minutes")
    private Double recommendedTimeUtcOffsetInMinutes;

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

    /**
     * 钟带,其中有仓库.
     */
    @JsonProperty("warehouse_timezone")
    private String warehouseTimezone;
}
