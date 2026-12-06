package io.github.syttz.ozon4j.model.pricingstrategy;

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
public class GetStrategyListResponseStrategy {

    /**
     * 战略标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 战略的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 战略类型: - {@code MIN_EXT_PRICE} 系统, - {@code COMP_PRICE} 用户.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 最后的战略变更类型: - {@code strategyEnabled} 恢复, - {@code strategyDisabled} 停止, - {@code strategyChanged} 更新, - {@code strategyCreated} 创建, - {@code strategyItemsListChanged} 改变了战略中的商品集.
     */
    @JsonProperty("update_type")
    private String updateType;

    /**
     * 最后一次修改的日期.
     */
    @JsonProperty("updated_at")
    private String updatedAt;

    /**
     * 战略中的商品数量.
     */
    @JsonProperty("products_count")
    private Long productsCount;

    /**
     * 选出的竞争对手数量.
     */
    @JsonProperty("competitors_count")
    private Long competitorsCount;

    /**
     * 战略状态: - {@code true} 启动, - {@code false} 关闭.
     */
    @JsonProperty("enabled")
    private Boolean enabled;
}
