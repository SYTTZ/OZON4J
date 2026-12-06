package io.github.syttz.ozon4j.model.fbs;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的尺寸.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V3PostingProductDetail {

    @JsonProperty("dimensions")
    private V3Dimensions dimensions;

    /**
     * 必须标记商品.
     *
     * 已废弃
     */
    @JsonProperty("mandatory_mark")
    private List<String> mandatoryMark;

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
     * 商品价格,包括折扣, 这个值在商品卡上显示.
     */
    @JsonProperty("price")
    private String price;

    /**
     * 珠宝的唯一标识号码 (UIN).
     */
    @JsonProperty("jw_uin")
    private List<Object> jwUin;

    /**
     * 您的价格的货币. 与个人办公室设置中的货币相匹配. 可能的值: - {@code RUB}  俄罗斯卢布, - {@code BYN}  白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 标志着商品可追踪.
     */
    @JsonProperty("is_blr_traceable")
    private Boolean isBlrTraceable;

    /**
     * 如果森购买了商品.，则为 {@code true}
     */
    @JsonProperty("is_marketplace_buyout")
    private Boolean isMarketplaceBuyout;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 如果商品可以被入，则为 {@code true}
     */
    @JsonProperty("sealing_allowed")
    private Boolean sealingAllowed;

    /**
     * 标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识标识
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 如果权重的货物，则为 {@code true}
     */
    @JsonProperty("is_weight_needed")
    private Boolean isWeightNeeded;

    /**
     * 标本的最大重量.
     */
    @JsonProperty("weight_max")
    private Double weightMax;

    /**
     * 标本的最小重量.
     */
    @JsonProperty("weight_min")
    private Double weightMin;

    /**
     * 如果有IMEI,则是{@code true}.
     */
    @JsonProperty("has_imei")
    private Boolean hasImei;
}
