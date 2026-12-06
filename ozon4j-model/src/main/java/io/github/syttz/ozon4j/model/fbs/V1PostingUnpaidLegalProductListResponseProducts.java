package io.github.syttz.ozon4j.model.fbs;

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
public class V1PostingUnpaidLegalProductListResponseProducts {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 它们的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 引用商品的图像.
     */
    @JsonProperty("image_url")
    private String imageUrl;
}
