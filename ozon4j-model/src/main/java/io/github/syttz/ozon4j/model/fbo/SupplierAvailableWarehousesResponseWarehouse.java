package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收藏一个.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierAvailableWarehousesResponseWarehouse {

    /**
     * 仓库标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 仓库名称.
     */
    @JsonProperty("name")
    private String name;
}
