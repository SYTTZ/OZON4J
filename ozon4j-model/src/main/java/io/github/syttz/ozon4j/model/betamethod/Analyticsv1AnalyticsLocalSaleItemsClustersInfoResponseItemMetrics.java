package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于销售局部的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetrics {

    @JsonProperty("attention_level")
    private Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsAttentionLevelEnum attentionLevel;

    /**
     * 影响过度支付的比例.
     */
    @JsonProperty("impact_share")
    private Double impactShare;

    @JsonProperty("local_data")
    private Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsLocalData localData;

    @JsonProperty("overpayment")
    private Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsOverpayment overpayment;

    /**
     * 后勤费用过剩的原因.
     */
    @JsonProperty("overpayment_reasons")
    private List<Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsOverpaymentReason> overpaymentReasons;

    /**
     * 推的商品价格.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 推的货物数量.
     */
    @JsonProperty("recommended_supply")
    private Integer recommendedSupply;
}
