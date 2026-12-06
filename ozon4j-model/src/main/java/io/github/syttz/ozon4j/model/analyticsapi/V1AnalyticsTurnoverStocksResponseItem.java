package io.github.syttz.ozon4j.model.analyticsapi;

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
public class V1AnalyticsTurnoverStocksResponseItem {

    /**
     * 过去60天的平均每天销售商品数量.
     */
    @JsonProperty("ads")
    private Double ads;

    /**
     * 剩下的货物,一块.
     */
    @JsonProperty("current_stock")
    private Long currentStock;

    /**
     * 剩余的商品需要多少天,考虑到每天的平均销售额?
     */
    @JsonProperty("idc")
    private Double idc;

    /**
     * 剩余货物水平: - {@code GRADES_NONE} 预计将会出货; - {@code GRADES_NOSALES} 没有销售; - {@code GRADES_GREEN} 绿色,好; - {@code GRADES_YELLOW} 黄色,中等; - {@code GRADES_RED} 红色,坏; - {@code GRADES_CRITICAL} 危险.
     *
     * 默认值：GRADES_NONE
     */
    @JsonProperty("idc_grade")
    private V1AnalyticsTurnoverStocksResponseItemIdcgrade idcGrade;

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
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 实际的日期转换率.
     */
    @JsonProperty("turnover")
    private Double turnover;

    /**
     * 转换率: - {@code GRADES_NONE} 预计将会出货; - {@code GRADES_NOSALES} 没有销售; - {@code GRADES_GREEN} 绿色,好; - {@code GRADES_YELLOW} 黄色,中; - {@code GRADES_RED} 红色,坏; - {@code GRADES_CRITICAL} 危急.
     *
     * 默认值：GRADES_NONE
     */
    @JsonProperty("turnover_grade")
    private V1AnalyticsTurnoverStocksResponseItemTurnovergrade turnoverGrade;
}
