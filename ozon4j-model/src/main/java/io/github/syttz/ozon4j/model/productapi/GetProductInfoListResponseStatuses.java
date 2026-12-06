package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的状态信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseStatuses {

    /**
     * 如果产品是正确的，则为 {@code true}
     */
    @JsonProperty("is_created")
    private Boolean isCreated;

    /**
     * 管理权的地位.
     */
    @JsonProperty("moderate_status")
    private String moderateStatus;

    /**
     * 商品的状态.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 商品的状态描述.
     */
    @JsonProperty("status_description")
    private String statusDescription;

    /**
     * 产品的状态,产品出现错误.
     */
    @JsonProperty("status_failed")
    private String statusFailed;

    /**
     * 商品的名称.
     */
    @JsonProperty("status_name")
    private String statusName;

    /**
     * 描述自己的身份.
     */
    @JsonProperty("status_tooltip")
    private String statusTooltip;

    /**
     * 现在是最后一次变更.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("status_updated_at")
    private OffsetDateTime statusUpdatedAt;

    /**
     * 证实身份.
     */
    @JsonProperty("validation_status")
    private String validationStatus;
}
