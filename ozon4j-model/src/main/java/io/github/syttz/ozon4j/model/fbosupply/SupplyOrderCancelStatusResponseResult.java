package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于取消供应申请的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderCancelStatusResponseResult {

    /**
     * 如果交付的申请被取消，则为 {@code true}
     */
    @JsonProperty("is_order_cancelled")
    private Boolean isOrderCancelled;

    /**
     * 取消的货物列表.
     */
    @JsonProperty("supplies")
    private List<SupplyOrderCancelStatusResponseCancelSupplyResults> supplies;
}
