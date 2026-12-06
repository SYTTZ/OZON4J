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
public class V2ProductInfoPicturesResponseItem {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 引用了主图.
     */
    @JsonProperty("primary_photo")
    private List<String> primaryPhoto;

    /**
     * 商品照片中的链接.
     */
    @JsonProperty("photo")
    private List<String> photo;

    /**
     * 链接到上传的颜色样本.
     */
    @JsonProperty("color_photo")
    private List<String> colorPhoto;

    /**
     * 商品图像错误列表.
     */
    @JsonProperty("errors")
    private List<V2ProductInfoPicturesResponseError> errors;
}
