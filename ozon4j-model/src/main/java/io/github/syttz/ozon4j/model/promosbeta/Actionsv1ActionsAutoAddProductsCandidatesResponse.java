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
public class Actionsv1ActionsAutoAddProductsCandidatesResponse {

    /**
     * 汽车补充的可用商品列表.
     */
    @JsonProperty("products")
    private List<Actionsv1ActionsAutoAddProductsCandidatesResponseProducts> products;

    /**
     * 商品数量.
     */
    @JsonProperty("total")
    private Long total;
}
