package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class V1CommentListResponse {

    /**
     * 关于评论的信息.
     */
    @JsonProperty("comments")
    private List<CommentListResponseComment> comments;

    /**
     * 交付中的元素数量.
     */
    @JsonProperty("offset")
    private Integer offset;
}
