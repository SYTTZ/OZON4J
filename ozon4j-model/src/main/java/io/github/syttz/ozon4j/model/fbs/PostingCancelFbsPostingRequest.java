package io.github.syttz.ozon4j.model.fbs;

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
public class PostingCancelFbsPostingRequest {

    /**
     * 取消发货的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private Long cancelReasonId;

    /**
     * 如果是{@code cancel_reason_id = 402},则必须设置.
     */
    @JsonProperty("cancel_reason_message")
    private String cancelReasonMessage;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
