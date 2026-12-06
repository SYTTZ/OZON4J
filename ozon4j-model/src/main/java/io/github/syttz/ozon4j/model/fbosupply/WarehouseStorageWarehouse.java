package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 存储库供应,用{@code DIRECT}类型.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseStorageWarehouse {

    /**
     * 存储库的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 存储库的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 存储库的标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
