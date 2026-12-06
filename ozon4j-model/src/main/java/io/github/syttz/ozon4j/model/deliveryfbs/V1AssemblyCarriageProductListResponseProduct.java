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
public class V1AssemblyCarriageProductListResponseProduct {

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 引用商品的图像.
     */
    @JsonProperty("picture_url")
    private String pictureUrl;

    /**
     * 发货号码.
     */
    @JsonProperty("posting_numbers")
    private List<String> postingNumbers;

    /**
     * 商品名称.
     */
    @JsonProperty("product_name")
    private String productName;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Long quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
