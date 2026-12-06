package io.github.syttz.ozon4j.model.fbs;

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
public class PostingPostingProductCancelRequest {

    /**
     * 取消货物发送的原因的标识.
     */
    @JsonProperty("cancel_reason_id")
    private Long cancelReasonId;

    /**
     * 必须的字段. 取消的信息.
     */
    @JsonProperty("cancel_reason_message")
    private String cancelReasonMessage;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<PostingProductCancelRequestItem> items;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;
}
