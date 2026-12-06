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
public class Productv4GetProductAttributesV4ResponseResult {

    /**
     * 商品的特征列表.
     */
    @JsonProperty("attributes")
    private List<ProductGetProductAttributesV4ResponseAttribute> attributes;

    /**
     * 定义值的特性识别符列表.
     */
    @JsonProperty("attributes_with_defaults")
    private List<Long> attributesWithDefaults;

    /**
     * 编码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 所有商品的条码.
     */
    @JsonProperty("barcodes")
    private List<Object> barcodes;

    /**
     * 类目标识符. 使用 [/v1/description-category/attribute](#operation/DescriptionCategoryAPI_GetAttributes) 和 [/v1/description-category/attribute/values](#operation/DescriptionCategoryAPI_GetAttributeValues) 方法.
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 广告颜色.
     */
    @JsonProperty("color_image")
    private String colorImage;

    /**
     * 它们是个对象.
     */
    @JsonProperty("complex_attributes")
    private List<GetProductAttributesV4ResponseAttribute> complexAttributes;

    /**
     * 它们深度.
     */
    @JsonProperty("depth")
    private Long depth;

    /**
     * 尺寸测量单位: - {@code mm} 毫米, - {@code cm} 厘米, - {@code in} 英寸.
     */
    @JsonProperty("dimension_unit")
    private String dimensionUnit;

    /**
     * 包装的高度.
     */
    @JsonProperty("height")
    private Long height;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 图像链接的数量,图像的顺序类似于商品卡的顺序.
     */
    @JsonProperty("images")
    private List<GetProductAttributesResponseImage> images;

    @JsonProperty("model_info")
    private V4GetProductAttributesResponseModelInfo modelInfo;

    /**
     * 商品名称.
     *
     * 长度：最多 500 个字符。
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 文件的数量.
     */
    @JsonProperty("pdf_list")
    private List<V4GetProductAttributesResponsePdf> pdfList;

    /**
     * 引用商品的主要图像.
     */
    @JsonProperty("primary_image")
    private String primaryImage;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private String sku;

    /**
     * 商品类型标识符.
     */
    @JsonProperty("type_id")
    private Long typeId;

    /**
     * 货物重量在包装中.
     */
    @JsonProperty("weight")
    private Long weight;

    /**
     * 衡量量量单位.
     */
    @JsonProperty("weight_unit")
    private String weightUnit;

    /**
     * 包装的纬度.
     */
    @JsonProperty("width")
    private Long width;
}
