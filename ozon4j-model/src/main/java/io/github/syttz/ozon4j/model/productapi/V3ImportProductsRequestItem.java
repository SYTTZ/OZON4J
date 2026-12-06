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
public class V3ImportProductsRequestItem {

    /**
     * 产品的特性类目不同,可以在 [销售商知识库]https://seller-edu.ozon.ru/)或通过API查看.
     */
    @JsonProperty("attributes")
    private List<V3ImportProductsRequestAttribute> attributes;

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 营销颜色. 格式:可用云存储器中的图像链接地址. 链接图像格式  JPG.
     */
    @JsonProperty("color_image")
    private String colorImage;

    /**
     * 一个具有嵌入式属性的特性组.
     */
    @JsonProperty("complex_attributes")
    private List<V3ImportProductsRequestComplexAttribute> complexAttributes;

    /**
     * 您的价格货币. 输入的值必须与个人柜台设置中的货币相匹配. 默认输送的是{@code RUB} 俄罗斯卢布. 例如,如果您设置了元的互换货币,则输送的是{@code CNY},否则会出现错误. 美元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 包装的深度.
     */
    @JsonProperty("depth")
    private Integer depth;

    /**
     * 类目标识符.可以使用 [/v1/description-category/tree] (#operation/DescriptionCategoryAPI_GetTree) 获取.
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 新的类目标识符. 如果需要更改当前的类目,请指定它.
     */
    @JsonProperty("new_description_category_id")
    private Long newDescriptionCategoryId;

    /**
     * 尺寸测量单位: - {@code mm} 毫米, - {@code cm} 厘米, - {@code in} 英寸.
     */
    @JsonProperty("dimension_unit")
    private String dimensionUnit;

    /**
     * 地理限制  创建或编辑产品时,请填写个人办公室的设置.
     *
     * 已废弃
     */
    @JsonProperty("geo_names")
    private List<String> geoNames;

    /**
     * 包装的高度.
     */
    @JsonProperty("height")
    private Integer height;

    /**
     * 图像数组.图像在网站上显示的顺序与图像数组一样.如果不传输{@code primary_image}值,则该数组中的第一个图像将是商品的主要图像.如果您传输{@code primary_image}值,则传输到49个图像.如果{@code primary_image}设置空,则传输到50个图像.格式:可用云存储中的图像链接地址. 图像格式  JPG或 PNG.
     */
    @JsonProperty("images")
    private List<String> images;

    /**
     * 商品名称,500个字符以上.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符 条款. 行长最大是 50 个符号.
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 买家认为价格是色的,应该是{@code price}以上.
     */
    @JsonProperty("old_price")
    private String oldPrice;

    /**
     * 文件列表.
     */
    @JsonProperty("pdf_list")
    private List<ImportProductsRequestPdfList> pdfList;

    /**
     * 没有股票的商品价格,我们不会提高买家价格.
     */
    @JsonProperty("price")
    private String price;

    /**
     * 引用商品的主要图像.
     */
    @JsonProperty("primary_image")
    private String primaryImage;

    /**
     * 股票.
     */
    @JsonProperty("promotions")
    private List<ImportProductRequestPromotion> promotions;

    @JsonProperty("service_type")
    private V3ServiceType serviceType;

    /**
     * 商品类型标识符. 值可以从同样的 {@code type_id}参数中得到 [/v1/description-category/tree]的方法答案. 填写这个参数时,可以不给 {@code attibutes }一个 {@code id:8229}参数的属性, {@code type_id}将优先使用.
     */
    @JsonProperty("type_id")
    private Long typeId;

    /**
     * 商品的增值税率: - {@code 0} 不征收增值税, - {@code 0.05}  5%, - {@code 0.07}  7%, - {@code 0.1}  10%, - {@code 0.2}  20%, - {@code 0.22}  22%.
     */
    @JsonProperty("vat")
    private String vat;

    /**
     * 包装中的商品重量. 1000公斤的限制值或其他测量单位的转换量.
     */
    @JsonProperty("weight")
    private Integer weight;

    /**
     * 测量单位: - {@code g} 克, - {@code kg} 克, - {@code lb} 克.
     */
    @JsonProperty("weight_unit")
    private String weightUnit;

    /**
     * 包装的纬度.
     */
    @JsonProperty("width")
    private Integer width;
}
