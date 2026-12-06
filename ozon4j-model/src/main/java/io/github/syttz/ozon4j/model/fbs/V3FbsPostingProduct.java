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
public class V3FbsPostingProduct {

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
     * 商品价格.
     */
    @JsonProperty("price")
    private String price;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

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
     * 移动设备的IMEI列表.
     */
    @JsonProperty("imei")
    private List<String> imei;
}
