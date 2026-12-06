package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于货物供应的总体信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemBundleSummary {

    /**
     * 商品的总量,以升计.
     */
    @JsonProperty("rounded_total_volume_in_litres")
    private Double roundedTotalVolumeInLitres;

    /**
     * 交付中的 SKU 数量.
     */
    @JsonProperty("total_item_count")
    private Integer totalItemCount;

    /**
     * 货运单元数量
     */
    @JsonProperty("total_quantity")
    private Integer totalQuantity;
}
