package io.github.syttz.ozon4j.model.fbsr;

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
public class V4FbsPostingShipPackageV4RequestProduct {

    /**
     * 标识器,标识器.
     */
    @JsonProperty("exemplarsIds")
    private List<Long> exemplarsIds;

    /**
     * 卖家系统中的商品标识符  SKU.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 它们的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;
}
