package io.github.syttz.ozon4j.model.deliveryrfbs;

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
public class FbsPostingMoveStatusResponseMoveStatus {

    /**
     * 查询出现错误.
     */
    @JsonProperty("error")
    private String error;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 如果查询没有错误  {@code true}.
     */
    @JsonProperty("result")
    private Boolean result;
}
