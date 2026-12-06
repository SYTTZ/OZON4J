package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpOrderGetResponse {

    /**
     * 警告原因: - {@code ORDER_ATTENTION_TYPE_UNSPECIFIED} 未确定; - {@code OLD} 已过时的申请; - {@code TIME_SLOT_EXPIRED} 时段已过期.
     *
     * 默认值：ORDER_ATTENTION_TYPE_UNSPECIFIED
     */
    @JsonProperty("attention_reasons")
    private List<V1OrderAttentionTypeEnum> attentionReasons;

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_uuid")
    private String bundleUuid;

    /**
     * 如果申请可以取消，则为 {@code true}
     */
    @JsonProperty("can_be_cancelled")
    private Boolean canBeCancelled;

    @JsonProperty("cancellation_state")
    private io.github.syttz.ozon4j.model.draftdirect.V1CancellationState cancellationState;

    /**
     * 交货的日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_date")
    private OffsetDateTime createdDate;

    @JsonProperty("delivery_details")
    private Fbpv1DeliveryDetails deliveryDetails;

    /**
     * 标志标志.
     */
    @JsonProperty("draft_id")
    private Long draftId;

    /**
     * 如果有签署的文件，则为 {@code true}
     */
    @JsonProperty("has_consignment_note")
    private Boolean hasConsignmentNote;

    /**
     * 如果有标签，则为 {@code true}
     */
    @JsonProperty("has_label")
    private Boolean hasLabel;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果无法编辑输送，则为 {@code true}
     */
    @JsonProperty("locked")
    private Boolean locked;

    /**
     * 交货号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * 货物量.
     */
    @JsonProperty("package_units_count")
    private Integer packageUnitsCount;

    /**
     * 交货的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("receive_date")
    private OffsetDateTime receiveDate;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;

    @JsonProperty("status")
    private V1OrderStatusEnum status;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private String supplyId;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
