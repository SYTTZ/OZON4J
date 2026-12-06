package io.github.syttz.ozon4j.model.betamethod;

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
public class Postingv2PostingDigitalListResponsePostingsProducts {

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
     * 货物数量
     */
    @JsonProperty("quantity")
    private Long quantity;

    /**
     * 需要在货物发送时传输的数字货物代码数量.
     */
    @JsonProperty("required_qty_for_digital_code")
    private Integer requiredQtyForDigitalCode;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
