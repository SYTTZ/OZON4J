package io.github.syttz.ozon4j.model.rfbsreturns;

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
public class ReturnsRfbsGetV2ResponseRejectionReason {

    /**
     * 关于后续行动的线索.
     */
    @JsonProperty("hint")
    private String hint;

    /**
     * 原因的标识.
     */
    @JsonProperty("id")
    private Integer id;

    /**
     * 标志着是否需要发表评论.
     */
    @JsonProperty("is_comment_required")
    private Boolean isCommentRequired;

    /**
     * 描述原因.
     */
    @JsonProperty("name")
    private String name;
}
