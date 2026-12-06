package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CommentCreateRequest {

    /**
     * 评论更新: - {@code true} 状态将变为 {@code Processed}. - {@code false} 状态将不会变.
     */
    @JsonProperty("mark_review_as_processed")
    private Boolean markReviewAsProcessed;

    /**
     * 您回答的父母评论的身份标识符.
     */
    @JsonProperty("parent_comment_id")
    private String parentCommentId;

    /**
     * 报名证.
     */
    @JsonProperty("review_id")
    private String reviewId;

    /**
     * 评论的文字.
     */
    @JsonProperty("text")
    private String text;
}
