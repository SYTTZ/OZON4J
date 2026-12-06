package io.github.syttz.ozon4j.model.productapi;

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
public class Productv1ProductImportPicturesRequest {

    /**
     * 广告颜色.
     */
    @JsonProperty("color_image")
    private String colorImage;

    /**
     * 图像链接.图像在图像组中排列在网站上排列的顺序.图像组中的第一个图像将是主.
     */
    @JsonProperty("images")
    private List<String> images;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;
}
