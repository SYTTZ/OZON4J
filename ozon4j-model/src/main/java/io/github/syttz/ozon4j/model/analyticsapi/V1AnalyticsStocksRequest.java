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
public class V1AnalyticsStocksRequest {

    /**
     * 通过 [/v1/cluster/list] (#operation/SupplyDraftAPI_DraftClusterList) 获取这些标识符.
     */
    @JsonProperty("cluster_ids")
    private List<Long> clusterIds;

    /**
     * 商品标签过器: - {@code ITEM_ATTRIBUTE_NONE} 没有标签; - {@code ECONOM} 经济商品; - {@code NOVEL} 新品; - {@code DISCOUNT} 值货; - {@code FBS_RETURN} 回归FBS的商品; - {@code SUPER} 超级商品; - {@code MARKABLE} 标记的商品.
     */
    @JsonProperty("item_tags")
    private List<V1AnalyticsStocksRequestItemtagsItem> itemTags;

    /**
     * 选一个宏区块链集群标识符. 标识符可以通过 {@code macrolocal_cluster_ids} 方法 [/v1/cluster/list] (#operation/SupplyDraftAPI_DraftClusterList) 或通过 [/v2/cluster/list] (#operation/DraftClusterList) 方法获得.
     */
    @JsonProperty("macrolocal_cluster_ids")
    private List<Long> macrolocalClusterIds;

    /**
     * 产品的位置: - {@code PLACEMENT_ZONE_NONE} 未表示; - {@code CLOSED_ZONE} 封闭; - {@code DANGEROUS_GOOD} 危险产品; - {@code PRODUCTS_PLUS_17} 产品; - {@code SORT} 分类的产品; - {@code NON_SORT_MEZ} 未分类的产品; - {@code OVERSIZE} 大型产品; - {@code JEWELRY} 珠宝产品; - {@code UNRESOLVED} 尚未确定.
     */
    @JsonProperty("placement_zone")
    private List<V1AnalyticsStocksRequestPlacementzoneItem> placementZone;

    /**
     * 在Ozon  SKU系统中的商品标识器过器.
     *
     * 取值范围：最大值 100。
     */
    @JsonProperty("skus")
    private List<Long> skus;

    /**
     * 商品流动性状态过器: - {@code TURNOVER_GRADE_NONE} 没有流动性状态. - {@code DEFICIT}  短缺. 商品剩余量足以28天. - {@code POPULAR} 非常受欢迎. 商品剩余量足以2856天. - {@code ACTUAL} 受欢迎. 商品剩余量足以56120天. - {@code SURPLUS} 过剩. 商品销售缓慢,剩余量足以超过120天. - {@code NO_SALES}  没有销售. 商品没有销售在过去的28天. - {@code WAS_NO_SALES} 没有销售. 商品没有销售和剩余在过去的28天. - {@code RESTRICTED_NO_SALES} 没有销售,限. 商品没有销售超过120天. 这种商品 [不能添加到供应]https://seller-edu.ozon.ru/fbo/rabota-so-stokom/nehodovye-tovary). - {@code COLLECTING_DATA} 数据收集. 为了计算新商品的流动性,我们收集数据在交付后60天内. - {@code WAITING_FOR_SUPPLY} 我们预计交付. 货物在仓库里没有剩余品可销售. 开始收集数据. - {@code WAS_DEFICIT} 是短缺的. 货物在过去56天里是短缺的. 现在没有剩余品. - {@code WAS_POPULAR} 是非常受欢迎的. 货物在过去56天里非常受欢迎. 现在没有剩余品. - {@code WAS_ACTUAL} 是受欢迎的. 货物在过去56天里很受欢迎. 现在没有剩余品. ,这家{@code WAS_SURPLUS}是过剩的,这家货物已经过剩了56天,现在没有剩余物.
     */
    @JsonProperty("turnover_grades")
    private List<V1AnalyticsStocksRequestTurnovergradesItem> turnoverGrades;

    /**
     * 要只有需要标记的商品才能获得，请传 {@code true}
     */
    @JsonProperty("unmarked_stocks_only")
    private Boolean unmarkedStocksOnly;

    /**
     * 通过 [/v1/warehouse/list]#operation/WarehouseAPI_WarehouseList来获取标识符.
     */
    @JsonProperty("warehouse_ids")
    private List<Long> warehouseIds;
}
