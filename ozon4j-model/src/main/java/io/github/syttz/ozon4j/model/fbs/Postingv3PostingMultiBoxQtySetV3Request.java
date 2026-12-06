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
public class Postingv3PostingMultiBoxQtySetV3Request {

    /**
     * 许多机器的发射标识符.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 包装货物的盒子数量.
     */
    @JsonProperty("multi_box_qty")
    private Long multiBoxQty;
}
