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
public class Actionsv1ActionsProductsUpdateResponse {

    /**
     * 加入股票的商品标识符.
     */
    @JsonProperty("active_product_ids")
    private List<Long> activeProductIds;

    /**
     * 清单已被删除的商品标识符.
     */
    @JsonProperty("deactivated_product_ids")
    private List<Long> deactivatedProductIds;

    /**
     * 没有能加入到股票的商品列表.
     */
    @JsonProperty("rejected")
    private List<Actionsv1ActionsProductsUpdateResponseRejected> rejected;

    /**
     * 关于商品被删除的原因的信息.
     */
    @JsonProperty("warnings")
    private List<Actionsv1ActionsProductsUpdateResponseWarning> warnings;
}
