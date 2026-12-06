package io.github.syttz.ozon4j.model.orderapi;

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
public class OrderCancelCheckResponsePosting {

    /**
     * 如果发送可以取消，则为 {@code true}
     */
    @JsonProperty("cancellable")
    private Boolean cancellable;

    /**
     * 发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 原因是不能取消出货.
     */
    @JsonProperty("why_not_cancellable")
    private String whyNotCancellable;
}
