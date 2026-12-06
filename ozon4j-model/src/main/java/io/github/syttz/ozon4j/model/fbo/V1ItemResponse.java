package io.github.syttz.ozon4j.model.fbo;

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
public class V1ItemResponse {

    /**
     * 引用商品的图像.
     */
    @JsonProperty("icon_path")
    private String iconPath;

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
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 商品的条码.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 一个包装中的商品数量.
     */
    @JsonProperty("quant")
    private Integer quant;

    /**
     * 如果一个包装中的商品数量可以改变，则为 {@code true}
     */
    @JsonProperty("is_quant_editable")
    private Boolean isQuantEditable;

    /**
     * 商品量在升中.
     */
    @JsonProperty("volume_in_litres")
    private Double volumeInLitres;

    /**
     * 商品的量,以升计.
     */
    @JsonProperty("total_volume_in_litres")
    private Double totalVolumeInLitres;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("contractor_item_code")
    private String contractorItemCode;

    @JsonProperty("sfbo_attribute")
    private V1ItemSfboAttribute sfboAttribute;

    @JsonProperty("shipment_type")
    private V1BundleItemShipmentType shipmentType;

    /**
     * 可能的含义: - {@code EVSD_REQUIRED}  水墨认证的商品; - {@code MARKING_REQUIRED}  必须标记的商品; - {@code MARKING_POSSIBLE}  可能标记的商品; - {@code JEWELRY}  珠宝品标志的商品; - {@code TRACEABLE}  标志可追踪的商品; - {@code ETTN_REQUIRED} 具有可追踪性标志的商品,需要电子TTN; - {@code UNDEFINED} 未知的标签.
     */
    @JsonProperty("tags")
    private List<V1ItemResponseTagsItem> tags;

    /**
     * 产品放置区: - {@code UNSPECIFIED} 未表示; - {@code CLOSED_ZONE} 封闭区; - {@code DANGEROUS_GOODS} 危险类24的商品; - {@code PRODUCTS} 产品; - {@code SORT} 分类的商品; - {@code NON_SORT} 未分类的商品; - {@code OVERSIZE} 大型产品; - {@code JEWELRY} 珠宝产品; - {@code UNRESOLVED} 未知区.
     *
     * 默认值：UNSPECIFIED
     */
    @JsonProperty("placement_zone")
    private V1ItemResponsePlacementzone placementZone;
}
