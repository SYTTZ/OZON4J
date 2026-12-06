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
public class CommentListResponseComment {

    /**
     * 原因是我们不接受调节.
     */
    @JsonProperty("deviation_reason")
    private String deviationReason;

    /**
     * 排行量.
     */
    @JsonProperty("dislikes_amount")
    private Integer dislikesAmount;

    /**
     * 评论标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 如果官方留言,{@code false} 买家，则为 {@code true}
     */
    @JsonProperty("is_official")
    private Boolean isOfficial;

    /**
     * 如果评论由卖家留下,{@code false} 买家，则为 {@code true}
     */
    @JsonProperty("is_owner")
    private Boolean isOwner;

    /**
     * 如果评论发表，则为 {@code true}
     */
    @JsonProperty("is_published")
    private Boolean isPublished;

    /**
     * 如果评论被拒绝，则为 {@code true}
     */
    @JsonProperty("is_rejected")
    private Boolean isRejected;

    /**
     * 喜欢的人数.
     */
    @JsonProperty("likes_amount")
    private Integer likesAmount;

    /**
     * 答复的父母评论标识符.
     */
    @JsonProperty("parent_comment_id")
    private String parentCommentId;

    /**
     * 评论发布日期.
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
     * 评论的文字.
     */
    @JsonProperty("text")
    private String text;
}
