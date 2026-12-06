package io.github.syttz.ozon4j.model.fbo;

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
public class V1SupplyOrderStatusCounterResponseItem {

    /**
     * 申请人数.
     */
    @JsonProperty("count")
    private Integer count;

    @JsonProperty("order_state")
    private V1OrderState orderState;
}
