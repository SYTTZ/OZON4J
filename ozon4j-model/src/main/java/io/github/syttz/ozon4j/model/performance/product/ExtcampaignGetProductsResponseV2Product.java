package io.github.syttz.ozon4j.model.performance.product;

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
public class ExtcampaignGetProductsResponseV2Product {

    /**
     * Идентификатор товара: Ozon ID или SKU.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * &amp;lt;aside class="notice"&amp;gt; Только для стратегии «Средняя стоимость клика». &amp;lt;/aside&amp;gt;
     */
    @JsonProperty("bid")
    private Long bid;

    /**
     * &amp;lt;aside class="notice"&amp;gt; Только для стратегии «Целевой расход».&amp;lt;/aside&amp;gt;
     *
     * 取值范围：最小值 10，最大值 100。
     *
     * 默认值：15
     */
    @JsonProperty("targetCir")
    private Double targetCir;

    /**
     * Название товара.
     */
    @JsonProperty("title")
    private String title;

    /**
     * &amp;lt;aside class="notice"&amp;gt;Только для стратегии «Вывод в топ».&amp;lt;/aside&amp;gt;
     *
     * 默认值：Топ-20
     */
    @JsonProperty("topPosition")
    private Long topPosition;
}
