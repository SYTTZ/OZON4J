package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货标签.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplySupplyTags {

    /**
     * 如果已包含了冷流量货物供应方案，则为 {@code true}
     */
    @JsonProperty("freeze_stock_for_marking")
    private Boolean freezeStockForMarking;

    /**
     * 如果需要电子电报，则为 {@code true}
     */
    @JsonProperty("is_ettn_required")
    private Boolean isEttnRequired;

    /**
     * 如果在供应中,有水系统的认证商品，则为 {@code true}
     */
    @JsonProperty("is_evsd_required")
    private Boolean isEvsdRequired;

    /**
     * 如果在供应中有珠宝品，则为 {@code true}
     */
    @JsonProperty("is_jewelry")
    private Boolean isJewelry;

    /**
     * 如果在供应中,有可能标记的商品，则为 {@code true}
     */
    @JsonProperty("is_marking_possible")
    private Boolean isMarkingPossible;

    /**
     * 如果在交货中,有必须标记的商品，则为 {@code true}
     */
    @JsonProperty("is_marking_required")
    private Boolean isMarkingRequired;

    /**
     * 如果交付需要交付的 UPD，则为 {@code true}
     */
    @JsonProperty("is_utd")
    private Boolean isUtd;
}
