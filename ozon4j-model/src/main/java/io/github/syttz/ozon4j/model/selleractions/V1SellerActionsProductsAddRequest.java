package io.github.syttz.ozon4j.model.selleractions;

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
public class V1SellerActionsProductsAddRequest {

    /**
     * 查看该参数的值,使用 [/v1/seller-actions/list]
     */
    @JsonProperty("action_id")
    private Long actionId;

    /**
     * 商品信息.
     */
    @JsonProperty("products")
    private List<V1SellerActionsProductsAddRequestProduct> products;
}
