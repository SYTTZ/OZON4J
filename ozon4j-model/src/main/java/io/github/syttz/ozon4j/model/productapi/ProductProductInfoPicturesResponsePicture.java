package io.github.syttz.ozon4j.model.productapi;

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
public class ProductProductInfoPicturesResponsePicture {

    /**
     * 图像的标志是颜色的样本.
     */
    @JsonProperty("is_color")
    private Boolean isColor;

    /**
     * 标志着图像是主要图像.
     */
    @JsonProperty("is_primary")
    private Boolean isPrimary;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 如果调用[/v1/product/pictures/import]#operation/ProductAPI_ProductImportPictures),则方法的答案将始终是{@code imported} 图片未经处理.
     */
    @JsonProperty("state")
    private String state;

    /**
     * 链接图像的地址在公共云存储中. 链接图像格式是 JPG或 PNG.
     */
    @JsonProperty("url")
    private String url;
}
