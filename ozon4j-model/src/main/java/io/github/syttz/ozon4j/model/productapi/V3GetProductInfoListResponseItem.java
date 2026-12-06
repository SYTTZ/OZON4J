package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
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
public class V3GetProductInfoListResponseItem {

    /**
     * 商品可用性信息.
     */
    @JsonProperty("availabilities")
    private List<GetProductInfoListResponseAvailability> availabilities;

    /**
     * 所有商品的条码.
     */
    @JsonProperty("barcodes")
    private List<String> barcodes;

    /**
     * 产品的颜色图像.
     */
    @JsonProperty("color_image")
    private List<String> colorImage;

    /**
     * 关于委员会信息.
     */
    @JsonProperty("commissions")
    private List<GetProductInfoListResponseCommission> commissions;

    /**
     * 产品的日期和时间.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    /**
     * 货币.
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    @JsonProperty("declared_price")
    private ProductDeclaredPriceMoney declaredPrice;

    /**
     * 类目标识符. 使用 [/v1/description-category/attribute](#operation/DescriptionCategoryAPI_GetAttributes) 和 [/v1/description-category/attribute/values](#operation/DescriptionCategoryAPI_GetAttributeValues) 方法.
     */
    @JsonProperty("description_category_id")
    private Long descriptionCategoryId;

    /**
     * 子仓库的价值品.
     */
    @JsonProperty("discounted_fbo_stocks")
    private Integer discountedFboStocks;

    /**
     * 产品的创建或验证错误信息.
     */
    @JsonProperty("errors")
    private List<GetProductInfoListResponseError> errors;

    /**
     * 标志着,这项产品在Ozon仓库有价值的类似品.
     */
    @JsonProperty("has_discounted_fbo_item")
    private Boolean hasDiscountedFboItem;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 图像链接群.图像群中的图像是按网站排列排列的.如果没有指定{@code primary_image}参数,则对商品的首个图像是主要的.
     */
    @JsonProperty("images")
    private List<String> images;

    /**
     * 如果货物被手动存档，则为 {@code true}
     */
    @JsonProperty("is_archived")
    private Boolean isArchived;

    /**
     * 如果商品自动存档，则为 {@code true}
     */
    @JsonProperty("is_autoarchived")
    private Boolean isAutoarchived;

    /**
     * 标志:如果商品被销售者创建为被估值的 {@code true}. - 如果商品未被估值或被估值的Ozon {@code false}.
     */
    @JsonProperty("is_discounted")
    private Boolean isDiscounted;

    /**
     * 如果只有FBS方案的产品，则为 {@code true}
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    /**
     * 如果预付可能，则为 {@code true}
     *
     * 已废弃
     */
    @JsonProperty("is_prepayment_allowed")
    private Boolean isPrepaymentAllowed;

    /**
     * 超级商品标志.
     */
    @JsonProperty("is_super")
    private Boolean isSuper;

    /**
     * 商品价格的低值值,是股票的自动使用,股票的自动补充和价格策略.
     */
    @JsonProperty("min_price")
    private String minPrice;

    @JsonProperty("model_info")
    private GetProductInfoListResponseModelInfo modelInfo;

    /**
     * 他们的名字.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 买家看来价格是很高的.
     */
    @JsonProperty("old_price")
    private String oldPrice;

    /**
     * 没有股票的商品价格,我们不会提高买家价格.
     */
    @JsonProperty("price")
    private String price;

    @JsonProperty("price_indexes")
    private GetProductInfoListResponsePriceIndexes priceIndexes;

    /**
     * 商品的主要图像.
     */
    @JsonProperty("primary_image")
    private List<String> primaryImage;

    /**
     * 股票.
     */
    @JsonProperty("promotions")
    private List<V3GetProductInfoListResponsePromotion> promotions;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 关于产品创建来源的信息.自2023年7月1日起,卖家将根据SDS创建产品.
     */
    @JsonProperty("sources")
    private List<GetProductInfoListResponseSource> sources;

    @JsonProperty("statuses")
    private GetProductInfoListResponseStatuses statuses;

    @JsonProperty("stocks")
    private GetProductInfoListResponseStocks stocks;

    /**
     * 商品类型标识符.
     */
    @JsonProperty("type_id")
    private Long typeId;

    /**
     * 商品最后一次更新日期.
     *
     * 时间格式：ISO 8601 UTC，必须以 {@code Z} 结尾，形如 {@code 2026-01-15T10:00:00Z}。
     *
     * 直接构造：{@code OffsetDateTime.parse("2026-01-15T10:00:00Z")}
     *
     * 北京时间转 UTC：{@code OffsetDateTime.of(2026, 1, 15, 18, 0, 0, 0, ZoneOffset.ofHours(8)).withOffsetSameInstant(ZoneOffset.UTC)} 得到 {@code 2026-01-15T10:00Z}。
     */
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    /**
     * 商品的增值税率.
     */
    @JsonProperty("vat")
    private String vat;

    @JsonProperty("visibility_details")
    private GetProductInfoListResponseVisibilityDetails visibilityDetails;

    /**
     * 商品的量重.
     */
    @JsonProperty("volume_weight")
    private Double volumeWeight;
}
