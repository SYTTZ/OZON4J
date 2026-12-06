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
public class V1AssemblyCarriageProductListResponse {

    /**
     * 如果设置空,则数据就没有了.
     */
    @JsonProperty("cursor")
    private String cursor;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<V1AssemblyCarriageProductListResponseProduct> products;
}
