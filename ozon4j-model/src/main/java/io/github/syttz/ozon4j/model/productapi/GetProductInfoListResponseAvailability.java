package io.github.syttz.ozon4j.model.productapi;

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
public class GetProductInfoListResponseAvailability {

    /**
     * 商品可用性: - {@code HIDDEN} 隐藏; - {@code AVAILABLE} 可用; - {@code UNAVAILABLE} 不可用, SKU已删除.
     */
    @JsonProperty("availability")
    private GetProductInfoListResponseAvailabilityAvailability availability;

    /**
     * 商品隐藏的原因.
     */
    @JsonProperty("reasons")
    private List<AvailabilityReason> reasons;

    /**
     * 商品的标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 引用一个来源.
     */
    @JsonProperty("source")
    private String source;
}
