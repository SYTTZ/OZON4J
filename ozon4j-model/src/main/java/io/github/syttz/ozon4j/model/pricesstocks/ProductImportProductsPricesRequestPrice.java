package io.github.syttz.ozon4j.model.pricesstocks;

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
public class ProductImportProductsPricesRequestPrice {

    /**
     * 为了启动和关闭自动应用可用的Ozon股票的属性: - 启动{@code ENABLED}; - 关闭{@code DISABLED}; - 没有改变{@code UNKNOWN}; 默认传输. 例如,如果你之前启动了自动增添,但不想关闭它,请传输{@code UNKNOWN}. 如果您在此参数中传输{@code ENABLED},则将最低价格值设置在{@code min_price}参数中.
     *
     * 默认值：UNKNOWN
     *
     * 已废弃
     */
    @JsonProperty("auto_action_enabled")
    private ProductImportProductsPricesRequestPriceAutoactionenabled autoActionEnabled;

    /**
     * 为了启动和关闭在股票中自动添加商品的属性: - 启动{@code ENABLED} ; - 关闭{@code DISABLED} ; - 没有改变{@code UNKNOWN},默认传输.例如,如果你以前已经启动了自动添加商品在股票中,但不想关闭它,请传输{@code UNKNOWN}.
     *
     * 默认值：UNKNOWN
     */
    @JsonProperty("auto_add_to_ozon_actions_list_enabled")
    private ProductImportProductsPricesRequestPriceAutoaddtoozonactionslistenabled autoAddToOzonActionsListEnabled;

    /**
     * 您的价格货币. 输入的值必须与个人柜台设置中的货币相匹配. 默认输送的是{@code RUB} 俄罗斯卢布. 例如,如果您设置了元的互换货币,则输送的是{@code CNY},否则会出现错误. 美元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元,元
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 商品的公告价值. [详细介绍出售商知识库的公告价值]https://seller-edu.ozon.ru/libra/ceny-i-akcii/rabota-s-cenami/price-control#объявленная-стоимость)
     */
    @JsonProperty("declared_price")
    private String declaredPrice;

    /**
     * 股票参与管理 弹性增强: - {@code true} 自动添加商品到股票或增加折扣和增强,如果{@code price}参数中的值符合股票的条件; - {@code false}  {@code price}参数的值变化不会影响股票的参与.如果没有转让,参与地位不会发生任何变化.
     *
     * 已废弃
     */
    @JsonProperty("manage_elastic_boosting_through_price")
    private Boolean manageElasticBoostingThroughPrice;

    /**
     * 商品价格的低值值,是股票的自动使用,股票的自动补充和价格策略.
     */
    @JsonProperty("min_price")
    private String minPrice;

    /**
     * 要森在自动增持股票时考虑了股票限制和策略.，请传 {@code true}
     */
    @JsonProperty("min_price_for_auto_actions_enabled")
    private Boolean minPriceForAutoActionsEnabled;

    /**
     * 商品的价值.
     */
    @JsonProperty("net_price")
    private String netPrice;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 买家认为价格是色的,应该是{@code price}以上.
     */
    @JsonProperty("old_price")
    private String oldPrice;

    /**
     * 如果通过 [/v1/product/import/prices] (或 [/v1/actions/products/update]) 方法改变价格,则价值将在商品卡上更新.&amp;lt;br&amp;gt; [详细信息]https://seller-edu.ozon.ru/libra/ceny-i-akcii/akcii-skidki-i-kupony/akcii-ozon/upravlenie-tovrami-v-akciyah)
     */
    @JsonProperty("price")
    private String price;

    /**
     * 实现价格策略自动应用: - {@code ENABLED} 启用. 设置对股票和策略的限制值在 {@code min_price} 参数中. - {@code DISABLED} 关闭. 删除商品从策略中. - {@code UNKNOWN} 不改变.
     *
     * 默认值：UNKNOWN
     */
    @JsonProperty("price_strategy_enabled")
    private ProductImportProductsPricesRequestPricePricestrategyenabled priceStrategyEnabled;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 如果常规商品和经济商品的物品相匹配,请使用这个参数. 为了更新价格,请: - 常规商品的价值,请输入{@code 1}; - 经济商品的量,请输入其量.
     */
    @JsonProperty("quant_size")
    private Long quantSize;

    /**
     * 商品的增值税率: - {@code 0} 不征收增值税, - {@code 0.05}  5%, - {@code 0.07}  7%, - {@code 0.1}  10%, - {@code 0.2}  20%, - {@code 0.22}  22%.
     */
    @JsonProperty("vat")
    private String vat;
}
