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
public class Postingv3PostingFboListResponsePostingsProducts {

    /**
     * 服务和数字商品的激活码.
     */
    @JsonProperty("digital_codes")
    private List<String> digitalCodes;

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
    private MoneypostingMoney price;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Long quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
