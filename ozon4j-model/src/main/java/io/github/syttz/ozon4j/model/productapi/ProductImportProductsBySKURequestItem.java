package io.github.syttz.ozon4j.model.productapi;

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
public class ProductImportProductsBySKURequestItem {

    /**
     * 商品名称,500个字符.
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
     * 没有股票的商品价格,我们不会提高买家价格.
     */
    @JsonProperty("price")
    private String price;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品的增值税率: - {@code 0} 不征收增值税, - {@code 0.05}  5%, - {@code 0.07}  7%, - {@code 0.1}  10%, - {@code 0.2}  20%, - {@code 0.22}  22%.
     */
    @JsonProperty("vat")
    private String vat;

    /**
     * 您的价格货币. 输入的值必须与个人柜台设置中的货币相匹配. 默认输送的是{@code RUB} 俄罗斯卢布. 例如,如果您设置了元的互换货币,则输送的是{@code CNY},否则会出现错误. 美元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元
     */
    @JsonProperty("currency_code")
    private String currencyCode;
}
