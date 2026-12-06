package io.github.syttz.ozon4j.model.fbosupply;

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
public class ClusterWarehouse {

    @JsonProperty("availability_status")
    private WarehouseAvailabilityStatus availabilityStatus;

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 运输不到的商品. 参数值使用 [/v1/supply-order/bundle] (#operation/SupplyOrderBundle) 方法,以获取详细信息.
     */
    @JsonProperty("restricted_bundle_id")
    private String restrictedBundleId;

    @JsonProperty("storage_warehouse")
    private WarehouseStorageWarehouse storageWarehouse;

    /**
     * 货物标签在供应申请中: - {@code UNSPECIFIED} 未确定; - {@code TRACEABLE} 具有可追踪性标志的商品; - {@code ETTN_REQUIRED} 需要电子信息记录的商品; - {@code EVSD_REQUIRED} 具有水认证的商品; - {@code MARKING_REQUIRED} 具有强制标记的商品; - {@code MARKING_POSSIBLE} 具有可能标记的商品; - {@code JEWELRY} 珠宝品标志的商品; - {@code FREEZE_STOCK_FOR_MARKING_AFTER_ACCEPTANCE} 冷的流量,用于有标记的商品,并未交付的商品; - {@code UTD_REQUIRED} 具有强制性商品; - {@code UNDEFINED} 未知.
     */
    @JsonProperty("supply_tags")
    private List<WarehouseSupplyTagEnum> supplyTags;

    /**
     * 库存级别在集团中,只适用于{@code DIRECT}类型的货物.
     */
    @JsonProperty("total_rank")
    private Integer totalRank;

    /**
     * 库存评级.
     */
    @JsonProperty("total_score")
    private Double totalScore;
}
