package io.github.syttz.ozon4j.model.digital;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostingPostingProduct {

    /**
     * 您的价格的货币.与个人办公室设置中的货币相匹配. 可能的值: - {@code RUB} 俄罗斯卢布, - {@code BYN} 白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("currency_code")
    private String currencyCode;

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
     * 需要通过货物发送的数字货物代码数量.
     */
    @JsonProperty("required_qty_for_digital_code")
    private Integer requiredQtyForDigitalCode;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
