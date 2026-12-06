package io.github.syttz.ozon4j.model.fboposting;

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
public class V1PostingCancelRequest {

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 取消的原因的标识.
     */
    @JsonProperty("reason_id")
    private Integer reasonId;

    /**
     * 更多关于取消的信息.
     */
    @JsonProperty("reason_message")
    private String reasonMessage;
}
