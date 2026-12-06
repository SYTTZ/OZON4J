package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 注意：文档要求 `description` 必填，但没有给出它的定义，已忽略。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SellerActionsCreateMultiLevelDiscountRequest {

    /**
     * 活动结束日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_end")
    private OffsetDateTime dateEnd;

    /**
     * 活动开始日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("date_start")
    private OffsetDateTime dateStart;

    /**
     * 现在,我们有很多优惠.
     */
    @JsonProperty("discount_levels")
    private List<V1SellerActionsCreateMultiLevelDiscountRequestDiscountLevel> discountLevels;

    @JsonProperty("discount_type")
    private V1SellerActionsCreateMultiLevelDiscountRequestDiscountTypeEnum discountType;

    /**
     * 如果只有法人人使用的股票，则为 {@code true}
     */
    @JsonProperty("is_legal_entities_segment")
    private Boolean isLegalEntitiesSegment;

    /**
     * 股票的名称.
     *
     * 长度：至少 1 个字符。
     *
     * 长度：最多 256 个字符。
     */
    @JsonProperty("title")
    private String title;
}
