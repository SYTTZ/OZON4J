package io.github.syttz.ozon4j.model.cancellationapi;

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
public class V2ConditionalCancellationMoveV2Request {

    /**
     * 取消申请的标识符.
     */
    @JsonProperty("cancellation_id")
    private Long cancellationId;

    /**
     * 评论.
     */
    @JsonProperty("comment")
    private String comment;
}
