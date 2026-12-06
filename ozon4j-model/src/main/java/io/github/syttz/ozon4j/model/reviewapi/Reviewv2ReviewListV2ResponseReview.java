package io.github.syttz.ozon4j.model.reviewapi;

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
public class Reviewv2ReviewListV2ResponseReview {

    /**
     * 评论量在回复时.
     */
    @JsonProperty("comments_amount")
    private Integer commentsAmount;

    /**
     * 报名证.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 如果评价参与了评分的计算，则为 {@code true}
     */
    @JsonProperty("is_rating_participant")
    private Boolean isRatingParticipant;

    @JsonProperty("order_status")
    private Reviewv2ReviewListV2ResponseReviewOrderStatusEnum orderStatus;

    /**
     * 评论的图像数量.
     */
    @JsonProperty("photos_amount")
    private Integer photosAmount;

    /**
     * 报道发布日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("published_at")
    private OffsetDateTime publishedAt;

    /**
     * 评价回复.
     */
    @JsonProperty("rating")
    private Integer rating;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    @JsonProperty("status")
    private Reviewv2ReviewListV2ResponseReviewStatusEnum status;

    /**
     * 报复文本.
     */
    @JsonProperty("text")
    private String text;

    /**
     * 视频数量在回复中.
     */
    @JsonProperty("videos_amount")
    private Integer videosAmount;
}
