package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilter {

    @JsonProperty("delivery_schema")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterDeliverySchemaEnum deliverySchema;

    /**
     * 商品类目.
     */
    @JsonProperty("description_categories")
    private List<Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterDescriptionCategory> descriptionCategories;

    /**
     * 运输集群标识符. 通过 [/v2/cluster/list]
     */
    @JsonProperty("macrolocal_cluster_from_ids")
    private List<Long> macrolocalClusterFromIds;

    /**
     * 运输集群标识符. 通过 [/v2/cluster/list]
     */
    @JsonProperty("macrolocal_cluster_to_ids")
    private List<Long> macrolocalClusterToIds;

    /**
     * 过度支付的原因: - {@code NO_SUPPLIES_TO_CLUSTER} 没有交付到集群中; - {@code MISSING_ITEMS_IN_CLUSTER} 所有商品都没有交付到集群中; - {@code FREQUENT_OUT_OF_STOCK} 经常货物会结束.
     */
    @JsonProperty("overpayment_reasons")
    private List<Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterOverpaymentReasonEnum> overpaymentReasons;

    @JsonProperty("period")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterPeriod period;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("skus")
    private List<String> skus;

    @JsonProperty("supply_period")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterSupplyPeriodEnum supplyPeriod;
}
