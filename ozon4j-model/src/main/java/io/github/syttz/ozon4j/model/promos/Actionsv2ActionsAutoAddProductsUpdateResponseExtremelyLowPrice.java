package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Actionsv2ActionsAutoAddProductsUpdateResponseExtremelyLowPrice {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("key")
    private Long key;

    /**
     * 商品价格.
     */
    @JsonProperty("value")
    private Double value;
}
