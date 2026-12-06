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
public class SupplyOrderDetailsResponseOrderTags {

    /**
     * 如果在交付申请中有超级经济的商品，则为 {@code true}
     */
    @JsonProperty("is_econom")
    private Boolean isEconom;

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
     * 如果在交付申请中有超级商品，则为 {@code true}
     */
    @JsonProperty("product_super_fbo")
    private Boolean productSuperFbo;
}
