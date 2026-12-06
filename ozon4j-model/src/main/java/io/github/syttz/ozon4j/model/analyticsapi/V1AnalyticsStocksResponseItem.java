package io.github.syttz.ozon4j.model.analyticsapi;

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
public class V1AnalyticsStocksResponseItem {

    /**
     * 过去28天的每天平均销售单位数量
     */
    @JsonProperty("ads")
    private Double ads;

    /**
     * 过去28天的平均每天销售量.
     */
    @JsonProperty("ads_cluster")
    private Double adsCluster;

    /**
     * 商品的数量,可供销售. 符合"可销售"列.
     */
    @JsonProperty("available_stock_count")
    private Integer availableStockCount;

    /**
     * 集群标识符. 通过 [/v1/cluster/list]#operation/SupplyDraftAPI_DraftClusterList 获取集群的详细信息.
     */
    @JsonProperty("cluster_id")
    private Long clusterId;

    /**
     * 集群的名称.
     */
    @JsonProperty("cluster_name")
    private String clusterName;

    /**
     * 整个集群中没有销售的数天.
     */
    @JsonProperty("days_without_sales")
    private Integer daysWithoutSales;

    /**
     * 集团没有销售的数天.
     */
    @JsonProperty("days_without_sales_cluster")
    private Integer daysWithoutSalesCluster;

    /**
     * 供应剩余额的数量可出口.
     */
    @JsonProperty("excess_stock_count")
    private Integer excessStockCount;

    /**
     * 商品的单位数量,用期已过.
     */
    @JsonProperty("expiring_stock_count")
    private Integer expiringStockCount;

    /**
     * 剩余货物数量,包括所有集群中28天的平均每天销售量.
     */
    @JsonProperty("idc")
    private Double idc;

    /**
     * 剩余货物需要多少天,包括集团28天的平均每天销售量.
     */
    @JsonProperty("idc_cluster")
    private Double idcCluster;

    /**
     * 货物数量在移动中.
     */
    @JsonProperty("inbound_replenishment")
    private Integer inboundReplenishment;

    /**
     * 标签: - {@code UNSPECIFIED} 未确定; - {@code ITEM_ATTRIBUTE_NONE} 没有标签; - {@code ECONOM} 经济商品; - {@code NOVEL} 新品; - {@code DISCOUNT} 被估值的商品; - {@code FBS_RETURN} 从FBS回归的商品; - {@code SUPER} 超级商品; - {@code MARKABLE} 标记的商品.
     */
    @JsonProperty("item_tags")
    private List<V1AnalyticsStocksResponseItemItemtagsItem> itemTags;

    /**
     * 通过 [/v1/cluster/list] (或 [/v2/cluster/list]#operation/SupplyDraftAPI_DraftClusterList) 或 [#operation/DraftClusterList) 获取集群信息.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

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
     * 检查的商品单位数量
     */
    @JsonProperty("other_stock_count")
    private Integer otherStockCount;

    /**
     * 货物数量为买家供货单.
     */
    @JsonProperty("outbound_pending_delivery")
    private Integer outboundPendingDelivery;

    /**
     * 准备出口的商品数量
     */
    @JsonProperty("outbound_returns_picking")
    private Integer outboundReturnsPicking;

    /**
     * 货物量准备出口.
     */
    @JsonProperty("outbound_returns_ready_to_ship")
    private Integer outboundReturnsReadyToShip;

    /**
     * 返回给卖家的商品数量.
     */
    @JsonProperty("outbound_returns_return_to_seller")
    private Integer outboundReturnsReturnToSeller;

    /**
     * 产品的位置: - {@code UNSPECIFIED} 未表示; - {@code CLOSED_ZONE} 封闭; - {@code DANGEROUS_GOOD} 危险产品; - {@code PRODUCTS} 产品; - {@code SORT} 分类的产品; - {@code NON_SORT} 未分类的产品; - {@code OVERSIZE} 大型产品; - {@code JEWELRY} 珠宝产品; - {@code UNRESOLVED} 尚未确定.
     */
    @JsonProperty("placement_zone")
    private List<V1AnalyticsStocksResponseItemPlacementzoneItem> placementZone;

    /**
     * 交付申请中的商品单位数量
     */
    @JsonProperty("requested_stock_count")
    private Integer requestedStockCount;

    /**
     * 商品的回归过程中的单位数量.
     */
    @JsonProperty("return_from_customer_stock_count")
    private Integer returnFromCustomerStockCount;

    /**
     * 您的申请中,准备出口的商品数量.
     */
    @JsonProperty("return_to_seller_stock_count")
    private Integer returnToSellerStockCount;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 排泄物可供出口的婚姻数量
     */
    @JsonProperty("stock_defect_stock_count")
    private Integer stockDefectStockCount;

    /**
     * 销售已取消的商品数量
     */
    @JsonProperty("stock_not_being_sold")
    private Integer stockNotBeingSold;

    /**
     * 供应可出口的婚姻数量
     */
    @JsonProperty("transit_defect_stock_count")
    private Integer transitDefectStockCount;

    /**
     * 货运单元数量在路上.
     */
    @JsonProperty("transit_stock_count")
    private Integer transitStockCount;

    /**
     * 货物流动性状态: - {@code UNSPECIFIED} 值未确定. - {@code TURNOVER_GRADE_NONE} 没有流动性状态. - {@code DEFICIT} 缺陷.货物剩余量足以28天. - {@code POPULAR} 非常受欢迎.货物剩余量足以2856天. - {@code ACTUAL} 受欢迎.货物剩余量足以56120天. - {@code SURPLUS} 过剩. 商品销售速度慢,剩余时间超过120天. - {@code NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code RESTRICTED_NO_SALES} 没有销售和剩余时间在过去28天. - {@code RESTRICTED_NO_SALES} 没有销售,有限. 为了计算新商品的流动性,我们在交付后60天内收集数据. - {@code WAITING_FOR_SUPPLY} 我们预计交付. 库存没有剩余可销售. 现在没有残留物. - {@code WAS_ACTUAL} 是流行的. 货物是流行的56天. 现在没有残留物. - {@code WAS_SURPLUS} 是过剩的. 货物是过剩的56天. 现在没有残留物.
     */
    @JsonProperty("turnover_grade")
    private V1AnalyticsStocksResponseItemTurnovergrade turnoverGrade;

    /**
     * 货物流动性状态在集群中: - {@code UNSPECIFIED} 值未确定. - {@code TURNOVER_GRADE_NONE} 没有流动性状态. - {@code DEFICIT} 缺陷.货物剩余量足以28天. - {@code POPULAR} 非常受欢迎.货物剩余量足以2856天. - {@code ACTUAL} 受欢迎.货物剩余量足以56120天. - {@code SURPLUS} 过剩. 商品销售速度慢,剩余时间超过120天. - {@code NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code WAS_NO_SALES} 没有销售. - {@code RESTRICTED_NO_SALES} 没有销售和剩余时间在过去28天. - {@code RESTRICTED_NO_SALES} 没有销售,有限. 为了计算新商品的流动性,我们在交付后60天内收集数据. - {@code WAITING_FOR_SUPPLY} 我们预计交付. 库存没有剩余可销售. 现在没有残留物. - {@code WAS_ACTUAL} 是流行的. 货物是流行的56天. 现在没有残留物. - {@code WAS_SURPLUS} 是过剩的. 货物是过剩的56天. 现在没有残留物.
     */
    @JsonProperty("turnover_grade_cluster")
    private V1AnalyticsStocksResponseItemTurnovergradecluster turnoverGradeCluster;

    /**
     * 货物准备销售的数量. 符合"准备销售"列.
     */
    @JsonProperty("valid_stock_count")
    private Integer validStockCount;

    /**
     * 标记的商品数量等待您的行动.
     */
    @JsonProperty("waiting_docs_stock_count")
    private Integer waitingDocsStockCount;

    /**
     * 标记的货物数量,等待出口.
     */
    @JsonProperty("waiting_docs_to_export_stock_count")
    private Integer waitingDocsToExportStockCount;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;

    /**
     * 仓库名称.
     */
    @JsonProperty("warehouse_name")
    private String warehouseName;
}
