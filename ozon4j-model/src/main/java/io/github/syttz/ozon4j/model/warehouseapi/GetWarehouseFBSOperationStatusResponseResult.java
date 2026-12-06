package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这就是手术结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetWarehouseFBSOperationStatusResponseResult {

    /**
     * 如果操作{@code CREATE_FBS_WAREHOUSE},将返回仓库的身份.
     */
    @JsonProperty("entity_id")
    private Long entityId;
}
