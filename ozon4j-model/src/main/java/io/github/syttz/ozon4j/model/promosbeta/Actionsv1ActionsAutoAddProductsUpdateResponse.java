package io.github.syttz.ozon4j.model.promosbeta;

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
public class Actionsv1ActionsAutoAddProductsUpdateResponse {

    /**
     * 价格低于最低的商品.
     */
    @JsonProperty("below_min_price")
    private List<Actionsv1ActionsAutoAddProductsUpdateResponseBelowMinPrice> belowMinPrice;

    /**
     * 商品的折扣超过70%.
     */
    @JsonProperty("extremely_low_price")
    private List<Actionsv1ActionsAutoAddProductsUpdateResponseExtremelyLowPrice> extremelyLowPrice;

    /**
     * 没有通过价格验证的商品列表.
     */
    @JsonProperty("failed_price")
    private List<Actionsv1ActionsAutoAddProductsUpdateResponseFailedPrice> failedPrice;

    /**
     * 商品的身份标识符,未能添加或更新.
     */
    @JsonProperty("rejected")
    private List<Actionsv1ActionsAutoAddProductsUpdateResponseRejected> rejected;

    /**
     * 商品的标识符,可以添加或更新.
     */
    @JsonProperty("updated_ids")
    private List<Long> updatedIds;
}
