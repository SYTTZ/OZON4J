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
public class ErrorItemsValidation {

    /**
     * 货物可供出货的限量.
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 备份供应标识符,之前已经创建.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    /**
     * 曲的商品.
     */
    @JsonProperty("rejected_items")
    private List<ItemsValidationRejectedItems> rejectedItems;
}
