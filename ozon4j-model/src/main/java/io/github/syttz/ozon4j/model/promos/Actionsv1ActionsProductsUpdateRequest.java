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
public class Actionsv1ActionsProductsUpdateRequest {

    /**
     * 通过 [/v1/actions]#operation/Promos来获取.
     */
    @JsonProperty("action_id")
    private Long actionId;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<Actionsv1ActionsProductsUpdateRequestProduct> products;
}
