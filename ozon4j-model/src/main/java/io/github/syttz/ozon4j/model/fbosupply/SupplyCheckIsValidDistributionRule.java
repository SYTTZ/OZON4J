package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物位置与交货组合的匹配规则.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckIsValidDistributionRule {

    /**
     * 配送的 SKU 数量.
     */
    @JsonProperty("count_distributed_sku")
    private Integer countDistributedSku;

    /**
     * 总 SKU 数量
     */
    @JsonProperty("count_sku_total")
    private Integer countSkuTotal;

    /**
     * 如果规则适用于当前的供应，则为 {@code true}
     */
    @JsonProperty("is_applicable")
    private Boolean isApplicable;

    /**
     * 货物位置和交付组件的比例.
     */
    @JsonProperty("percents_int")
    private Integer percentsInt;

    /**
     * 如果货物位置的组成与供应组成相匹配，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
