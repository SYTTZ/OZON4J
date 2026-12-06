package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交付申请的标签.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderOrderTags {

    /**
     * 如果交付的申请涉及到超级经济的商品，则为 {@code true}
     */
    @JsonProperty("is_econom")
    private Boolean isEconom;

    /**
     * 如果可通过快递运送，则为 {@code true}
     */
    @JsonProperty("is_pickup")
    private Boolean isPickup;

    /**
     * 标志着,这份物质中有量子.
     */
    @JsonProperty("is_quant")
    private Boolean isQuant;

    /**
     * 如果卖家连接到超级供应，则为 {@code true}
     */
    @JsonProperty("is_super_fbo")
    private Boolean isSuperFbo;

    /**
     * 如果虚拟的交付申请，则为 {@code true}
     */
    @JsonProperty("is_virtual")
    private Boolean isVirtual;

    /**
     * 首先,我们需要一个标识器.
     */
    @JsonProperty("original_supply_id")
    private Long originalSupplyId;

    /**
     * 如果交付的申请属于超级货物，则为 {@code true}
     */
    @JsonProperty("product_super_fbo")
    private Boolean productSuperFbo;

    /**
     * 卖家的仓库标识符.
     */
    @JsonProperty("seller_warehouse_id")
    private Long sellerWarehouseId;
}
