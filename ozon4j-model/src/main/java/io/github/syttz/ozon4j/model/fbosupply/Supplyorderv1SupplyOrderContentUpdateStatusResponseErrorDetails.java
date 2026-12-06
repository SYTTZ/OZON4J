package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于试图编辑商品组件的错误信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetails {

    /**
     * 备份供应的标识符,是之前建立的集群.
     */
    @JsonProperty("backup_supply_id")
    private Long backupSupplyId;

    /**
     * 错误代码: - {@code SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_LIMIT_EXCEEDED} 超过了供应中的商品变更限制; - {@code SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_BACKUP_SUPPLY_ALREADY_USED} 超过了供应的商品组合更新限制.
     */
    @JsonProperty("code")
    private List<Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetailsErrorDetailsCodeEnum> code;

    /**
     * 货物交付的变化限制.
     */
    @JsonProperty("items_quantity_limit")
    private Long itemsQuantityLimit;
}
