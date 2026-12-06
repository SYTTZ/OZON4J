package io.github.syttz.ozon4j.model.fbsr;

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
public class V6FbsPostingProductExemplarCreateOrGetV6Response {

    /**
     * 包装货物的盒子数量.
     */
    @JsonProperty("multi_box_qty")
    private Integer multiBoxQty;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 商品列表.
     */
    @JsonProperty("products")
    private List<FbsPostingProductExemplarCreateOrGetV6ResponseProduct> products;
}
