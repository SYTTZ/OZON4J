package io.github.syttz.ozon4j.model.promos;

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
public class Actionsv2ActionsAutoAddProductsUpdateResponse {

    /**
     * 价格低于最低的商品.
     */
    @JsonProperty("below_min_price")
    private List<Actionsv2ActionsAutoAddProductsUpdateResponseBelowMinPrice> belowMinPrice;

    /**
     * 已被删除的商品的标识符.
     */
    @JsonProperty("deactivated_ids")
    private List<Long> deactivatedIds;

    /**
     * 商品的折扣超过70%.
     */
    @JsonProperty("extremely_low_price")
    private List<Actionsv2ActionsAutoAddProductsUpdateResponseExtremelyLowPrice> extremelyLowPrice;

    /**
     * 没有通过价格验证的商品列表.
     */
    @JsonProperty("failed_price")
    private List<Actionsv2ActionsAutoAddProductsUpdateResponseFailedPrice> failedPrice;

    /**
     * 商品的标识符,可以添加或更新.
     */
    @JsonProperty("product_ids")
    private List<Long> productIds;

    /**
     * 商品的身份标识符,未能添加或更新.
     */
    @JsonProperty("rejected")
    private List<Actionsv2ActionsAutoAddProductsUpdateResponseRejected> rejected;

    /**
     * 商品警告列表.
     */
    @JsonProperty("warnings")
    private List<Actionsv2ActionsAutoAddProductsUpdateResponseWarningInfo> warnings;
}
