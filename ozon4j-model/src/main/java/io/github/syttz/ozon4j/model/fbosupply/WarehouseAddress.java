package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 卖家的仓库地址.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseAddress {

    /**
     * 现在,我有个地址.
     */
    @JsonProperty("address")
    private String address;

    /**
     * 城市.
     */
    @JsonProperty("city")
    private String city;

    @JsonProperty("coordinates")
    private WarehouseAddressCoordinates coordinates;

    /**
     * 国家的代码是ISO 2格式的.
     */
    @JsonProperty("country_code")
    private String countryCode;

    /**
     * 位置集群标识符.
     */
    @JsonProperty("macrolocal_cluster_id")
    private Long macrolocalClusterId;

    /**
     * 地区.
     */
    @JsonProperty("region")
    private String region;

    /**
     * 时间带.
     */
    @JsonProperty("timezone")
    private String timezone;
}
