package io.github.syttz.ozon4j.model.deliveryfbs;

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
public class V1AssemblyFbsProductListResponse {

    /**
     * 答案中没有所有商品返回的迹象: - {@code true}  给{@code offset}的其他值进行一次重复查询; - {@code false} 答案包含所有值.
     */
    @JsonProperty("has_next")
    private Boolean hasNext;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<AssemblyFbsProductListResponseProducts> products;

    /**
     * 商品数量.
     */
    @JsonProperty("products_count")
    private Integer productsCount;
}
