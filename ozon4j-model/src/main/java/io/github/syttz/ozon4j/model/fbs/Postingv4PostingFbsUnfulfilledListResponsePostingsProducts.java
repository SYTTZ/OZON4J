package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsProducts {

    /**
     * 移动设备的IMEI列表.
     */
    @JsonProperty("imei")
    private List<String> imei;

    /**
     * 如果监测的商品，则为 {@code true}
     */
    @JsonProperty("is_blr_traceable")
    private Boolean isBlrTraceable;

    /**
     * 如果森购买了商品.，则为 {@code true}
     */
    @JsonProperty("is_marketplace_buyout")
    private Boolean isMarketplaceBuyout;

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

    @JsonProperty("price")
    private io.github.syttz.ozon4j.model.fbo.MoneypostingMoney price;

    /**
     * 商品的颜色.
     */
    @JsonProperty("product_color")
    private String productColor;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 如果商品可以被入，则为 {@code true}
     */
    @JsonProperty("sealing_allowed")
    private Boolean sealingAllowed;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 货物重量在包装中.
     */
    @JsonProperty("weight")
    private Double weight;
}
