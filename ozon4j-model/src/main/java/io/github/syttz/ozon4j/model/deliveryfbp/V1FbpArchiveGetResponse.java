package io.github.syttz.ozon4j.model.deliveryfbp;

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
public class V1FbpArchiveGetResponse {

    /**
     * 接待证件的标识符.
     */
    @JsonProperty("act_file_uuid")
    private String actFileUuid;

    /**
     * 商品的认证清单的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    @JsonProperty("bundle_sku_summary")
    private V1ArchiveSkuSummary bundleSkuSummary;

    /**
     * 供货单类型的标识符.
     */
    @JsonProperty("business_flow_type_id")
    private Long businessFlowTypeId;

    /**
     * 交付申请的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_date")
    private OffsetDateTime createdDate;

    @JsonProperty("decline_reason")
    private V1ArchiveDeclineReason declineReason;

    @JsonProperty("delivery_details")
    private Fbpv1DeliveryDetails deliveryDetails;

    /**
     * 如果已形成收录文件，则为 {@code true}
     */
    @JsonProperty("has_act")
    private Boolean hasAct;

    /**
     * 如果标签已经形成，则为 {@code true}
     */
    @JsonProperty("has_label")
    private Boolean hasLabel;

    /**
     * 文件的编号.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 供货单标志.
     */
    @JsonProperty("order_draft_id")
    private Long orderDraftId;

    /**
     * 完成的货物标识符.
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
    private V1ArchiveStatusEnum status;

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
