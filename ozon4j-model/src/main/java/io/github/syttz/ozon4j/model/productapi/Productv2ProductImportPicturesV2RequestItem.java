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
public class Productv2ProductImportPicturesV2RequestItem {

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 商品的主要图像.
     */
    @JsonProperty("primary_image")
    private String primaryImage;

    /**
     * 广告颜色.
     */
    @JsonProperty("color_image")
    private String colorImage;

    /**
     * 图像链接列表.图像在列表中排列在网站上.如果未提交到{@code primary_image},则列表中的第一个图像将是主.
     */
    @JsonProperty("images")
    private List<String> images;
}
