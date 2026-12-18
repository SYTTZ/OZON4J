package io.github.syttz.ozon4j.model.performance.campaign;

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
public class ExtcampaignCampaignInList {

    /**
     * Идентификатор кампании.
     */
    @JsonProperty("id")
    private Long id;

    @JsonProperty("paymentType")
    private CamptypeCampaignTypeInList paymentType;

    /**
     * Название кампании.
     */
    @JsonProperty("title")
    private String title;

    @JsonProperty("state")
    private ExtcampaignCampaignState state;

    /**
     * Тип рекламируемой кампании
     */
    @JsonProperty("advObjectType")
    private String advObjectType;

    /**
     * Дата старта рекламной кампании.
     */
    @JsonProperty("fromDate")
    private String fromDate;

    /**
     * Дата завершения рекламной кампании.
     */
    @JsonProperty("toDate")
    private String toDate;

    @JsonProperty("autostopStatus")
    private AdvcamptypeAutostopStatus autostopStatus;

    /**
     * {@code true}, если кампания создана автоматически.
     */
    @JsonProperty("isAutocreated")
    private Boolean isAutocreated;

    /**
     * Бюджет рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
     */
    @JsonProperty("budget")
    private Long budget;

    /**
     * Дневной бюджет рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
     */
    @JsonProperty("dailyBudget")
    private Long dailyBudget;

    /**
     * Недельный бюджет рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
     */
    @JsonProperty("weeklyBudget")
    private Long weeklyBudget;

    @JsonProperty("placement")
    private ExtcampaignProductCampaignInListPlacement placement;

    /**
     * Стратегия, которая используется для кампании
     *
     * 默认值：NO_AUTO_STRATEGY
     */
    @JsonProperty("productAutopilotStrategy")
    private ExtcampaignCampaignInListProductAutopilotStrategy productAutopilotStrategy;

    @JsonProperty("autopilot")
    private ExtcampaignCampaignAutopilotProperties autopilot;

    /**
     * Дата создания кампании в формате RFC3339.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("createdAt")
    private OffsetDateTime createdAt;

    /**
     * Дата обновления кампании в формате RFC3339.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updatedAt")
    private OffsetDateTime updatedAt;

    /**
     * Режим создания и управления товарной рекламной кампанией
     *
     * 默认值：PRODUCT_CAMPAIGN_MODE_AUTO
     */
    @JsonProperty("productCampaignMode")
    private ExtcampaignCampaignInListProductCampaignMode productCampaignMode;
}
