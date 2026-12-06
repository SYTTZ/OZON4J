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
public class Actionsv2ActionsCandidatesResponse {

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<Actionsv2ActionsCandidatesResponseProduct> products;

    /**
     * 股票可供的商品总量.
     */
    @JsonProperty("total")
    private Long total;
}
