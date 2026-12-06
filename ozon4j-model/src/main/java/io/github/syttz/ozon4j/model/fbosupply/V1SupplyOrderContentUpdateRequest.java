package io.github.syttz.ozon4j.model.fbosupply;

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
public class V1SupplyOrderContentUpdateRequest {

    /**
     * 交付申请的新商品组件,最多是5000件.
     */
    @JsonProperty("items")
    private List<V1SupplyOrderContentUpdateRequestItem> items;

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
