package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于发货地点的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderDropOffWarehouse {

    /**
     * 发货地点的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 发货地点的名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 发货地点的标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
