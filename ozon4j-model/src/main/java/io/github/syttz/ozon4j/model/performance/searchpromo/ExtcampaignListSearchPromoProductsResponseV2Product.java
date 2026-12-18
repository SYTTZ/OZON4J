package io.github.syttz.ozon4j.model.performance.searchpromo;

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
public class ExtcampaignListSearchPromoProductsResponseV2Product {

    /**
     * Ставка за 1 заказ (CPO). Единица измерения — процент от цены товара.
     */
    @JsonProperty("bid")
    private Double bid;

    /**
     * Ставка за 1 заказ (CPO) в рублях.
     */
    @JsonProperty("bidPrice")
    private String bidPrice;

    /**
     * Ставка за 1 заказ (CPO) в рублях без участия в акции «Морковск».
     */
    @JsonProperty("bidWithoutAdditive")
    private Double bidWithoutAdditive;

    /**
     * Процент, на который участие в акции «Морковск» повышает ставку.
     */
    @JsonProperty("carrotsAdditive")
    private Double carrotsAdditive;

    @JsonProperty("carrotsStatus")
    private Mainpagev1CarrotsStatus carrotsStatus;

    @JsonProperty("hint")
    private ExtcampaignListSearchPromoProductsResponseV2Hint hint;

    /**
     * Адрес ссылки на изображение.
     */
    @JsonProperty("imageUrl")
    private String imageUrl;

    /**
     * {@code true}, если товар не заблокирован в продвижении в оплате за заказ.
     */
    @JsonProperty("isSearchPromoAvailable")
    private Boolean isSearchPromoAvailable;

    @JsonProperty("previousBid")
    private ExtcampaignListSearchPromoProductsResponseV2PreviousBid previousBid;

    /**
     * Предыдущее значение {@code visibilityIndex}.
     */
    @JsonProperty("previousVisibilityIndex")
    private String previousVisibilityIndex;

    /**
     * Цена товара.
     */
    @JsonProperty("price")
    private String price;

    /**
     * {@code true}, если включено продвижение товара в оплате за заказ.
     */
    @JsonProperty("searchPromoStatus")
    private Boolean searchPromoStatus;

    /**
     * SKU продвигаемого товара.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * Артикул продавца.
     */
    @JsonProperty("sourceSku")
    private String sourceSku;

    /**
     * Название товара.
     */
    @JsonProperty("title")
    private String title;

    @JsonProperty("views")
    private ExtcampaignListSearchPromoProductsResponseV2Views views;

    /**
     * Индекс видимости.
     */
    @JsonProperty("visibilityIndex")
    private String visibilityIndex;
}
