package io.github.syttz.ozon4j.model.premium;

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
public class V1AnalyticsProductQueriesResponseItem {

    /**
     * 类目名称.
     */
    @JsonProperty("category")
    private String category;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 按需销售.
     */
    @JsonProperty("gmv")
    private Double gmv;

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
     * 商品的中位. 只有注册 [Premium]https://seller-edu.ozon.ru/seller-rating/about-rating/premium-program)或 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus),,否则该字段将是空的.
     */
    @JsonProperty("position")
    private Double position;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 对于您的产品,Ozon上搜索的消费者数量.
     */
    @JsonProperty("unique_search_users")
    private Long uniqueSearchUsers;

    /**
     * 只有注册 [Premium]https://seller-edu.ozon.ru/seller-rating/about-rating/premium-program)或 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus),,否则该字段将空返回.
     */
    @JsonProperty("unique_view_users")
    private Long uniqueViewUsers;

    /**
     * 转换商品查看. 只需注册 [Premium]https://seller-edu.ozon.ru/seller-rating/about-rating/premium-program)或 [Premium Plus]https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus),,否则该字段将空返回.
     */
    @JsonProperty("view_conversion")
    private Double viewConversion;
}
