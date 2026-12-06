package io.github.syttz.ozon4j.model.notification;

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
public class Notificationv1NotificationListResponseNotification {

    /**
     * 访问状态: - {@code GREEN} 活跃; - {@code YELLOW} 不稳定; - {@code RED} 无法访问.
     */
    @JsonProperty("availability_status")
    private String availabilityStatus;

    /**
     * 访问可用性状态最后更新的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("availability_status_date")
    private OffsetDateTime availabilityStatusDate;

    /**
     * 连接的日期.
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
     * 关闭URL地址的原因: - 卖家关闭了{@code SELLER} ; - 由于无法访问,{@code AVAILABILITY} 被关闭了; - 管理员关闭了{@code ADMIN}.
     */
    @JsonProperty("disable_reason")
    private String disableReason;

    /**
     * 如果已启用URL，则为 {@code true}
     */
    @JsonProperty("enable")
    private Boolean enable;

    /**
     * 查看一个 URL 标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 按通知的类型,导致URL被禁用.
     */
    @JsonProperty("problematic_type")
    private String problematicType;

    /**
     * 管理员的原因.
     */
    @JsonProperty("reason_details")
    private String reasonDetails;

    /**
     * 关于这些信息的类型.
     */
    @JsonProperty("types")
    private List<Notificationv1NotificationListResponseNotificationNotificationType> types;

    /**
     * 现在,我们可以找到一个.
     */
    @JsonProperty("url")
    private String url;
}
