package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于仓库的位置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseAddressInfo {

    /**
     * 仓库的地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 纬度.
     */
    @JsonProperty("latitude")
    private Double latitude;

    /**
     * 经度.
     */
    @JsonProperty("longitude")
    private Double longitude;

    /**
     * 时间带.
     */
    @JsonProperty("utc")
    private String utc;
}
