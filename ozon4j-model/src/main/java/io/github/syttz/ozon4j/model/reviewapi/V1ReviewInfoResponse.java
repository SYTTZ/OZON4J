package io.github.syttz.ozon4j.model.reviewapi;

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
public class V1ReviewInfoResponse {

    /**
     * 评论量.
     */
    @JsonProperty("comments_amount")
    private Integer commentsAmount;

    /**
     * 评论中排名的数量.
     */
    @JsonProperty("dislikes_amount")
    private Integer dislikesAmount;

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

    /**
     * 评论中有多少人喜欢.
     */
    @JsonProperty("likes_amount")
    private Integer likesAmount;

    /**
     * 收购者回复的订单状态: - {@code DELIVERED} 已交付, - {@code CANCELLED} 已取消.
     */
    @JsonProperty("order_status")
    private String orderStatus;

    /**
     * 关于图片的信息.
     */
    @JsonProperty("photos")
    private List<ReviewInfoResponsePhoto> photos;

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

    /**
     * 退回状态: - {@code UNPROCESSED} 未经处理, - {@code PROCESSED} 已经过处理.
     */
    @JsonProperty("status")
    private String status;

    /**
     * 报复文本.
     */
    @JsonProperty("text")
    private String text;

    /**
     * 关于视频的信息.
     */
    @JsonProperty("videos")
    private List<ReviewInfoResponseVideo> videos;

    /**
     * 视频数量在回复中.
     */
    @JsonProperty("videos_amount")
    private Integer videosAmount;
}
