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
public class Actionsv1ActionsAutoAddProductsDeleteResponse {

    /**
     * 已删除的商品标识符.
     */
    @JsonProperty("product_ids")
    private List<Long> productIds;
}
