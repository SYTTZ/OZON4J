package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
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
public class V1GetStrategyResponseResult {

    /**
     * 竞争对手的名单.
     */
    @JsonProperty("competitors")
    private List<V1Competitor> competitors;

    /**
     * 战略状态: - {@code true} 启动, - {@code false} 关闭.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 战略的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 战略类型: - {@code MIN_EXT_PRICE} 系统战略, - {@code COMP_PRICE} 用户战略.
     */
    @JsonProperty("type")
    private String type;

    /**
     * 最后的战略变更类型: - {@code strategyEnabled} 恢复, - {@code strategyDisabled} 停止, - {@code strategyChanged} 更新, - {@code strategyCreated} 创建, - {@code strategyItemsListChanged} 改变了战略中的商品集.
     */
    @JsonProperty("update_type")
    private String updateType;
}
