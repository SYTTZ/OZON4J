package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetStrategyItemInfoResponseResult {

    /**
     * 战略标识符.
     */
    @JsonProperty("strategy_id")
    private String strategyId;

    /**
     * 如果商品参与价格策略，则为 {@code true}
     */
    @JsonProperty("is_enabled")
    private Boolean isEnabled;

    /**
     * 战略价格.
     */
    @JsonProperty("strategy_product_price")
    private Integer strategyProductPrice;

    /**
     * 战略定价日期.
     */
    @JsonProperty("price_downloaded_at")
    private String priceDownloadedAt;

    /**
     * 竞争对手的标识符.
     *
     * 已废弃
     */
    @JsonProperty("strategy_competitor_id")
    private Long strategyCompetitorId;

    /**
     * 引用一个竞争对手的商品.
     */
    @JsonProperty("strategy_competitor_product_url")
    private String strategyCompetitorProductUrl;
}
