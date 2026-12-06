package io.github.syttz.ozon4j.model.carriageapi;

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
public class Carriagev1CarriageContainerGetResponsePostingsProducts {

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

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
     * 引用商品的图像.
     */
    @JsonProperty("picture_url")
    private String pictureUrl;

    /**
     * 商品的颜色.
     */
    @JsonProperty("product_color")
    private String productColor;

    /**
     * 制造商的尺寸.
     */
    @JsonProperty("product_size_manufacturer")
    private String productSizeManufacturer;

    /**
     * 俄罗斯尺寸.
     */
    @JsonProperty("product_size_russian")
    private String productSizeRussian;
}
