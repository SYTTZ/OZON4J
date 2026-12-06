package io.github.syttz.ozon4j.model.deliveryfbpdraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftGetResponse {

    /**
     * 验证商品清单的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    @JsonProperty("cancellation_state")
    private io.github.syttz.ozon4j.model.draftdirect.V1CancellationState cancellationState;

    /**
     * 图案的创建日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decline_reason")
    private FbpDraftGetResponseDeclineReason declineReason;

    /**
     * 图案删除日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("deleted_at")
    private OffsetDateTime deletedAt;

    @JsonProperty("delivery_details")
    private V1fbpDeliveryDetails deliveryDetails;

    /**
     * 如果图案可以更改，则为 {@code true}
     */
    @JsonProperty("editable")
    private Boolean editable;

    /**
     * 标志标志.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 如果图案可以取消，则为 {@code true}
     */
    @JsonProperty("is_cancelable")
    private Boolean isCancelable;

    /**
     * 如果图案可以删除，则为 {@code true}
     */
    @JsonProperty("is_deletable")
    private Boolean isDeletable;

    /**
     * 如果登记可用，则为 {@code true}
     */
    @JsonProperty("is_registration_available")
    private Boolean isRegistrationAvailable;

    /**
     * 如果图案已被封锁，则为 {@code true}
     */
    @JsonProperty("locked")
    private Boolean locked;

    /**
     * 货物量.
     */
    @JsonProperty("package_units_count")
    private Integer packageUnitsCount;

    /**
     * 草稿的最新版本.
     */
    @JsonProperty("row_version")
    private Long rowVersion;

    @JsonProperty("status")
    private V1DraftStatusEnum status;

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
