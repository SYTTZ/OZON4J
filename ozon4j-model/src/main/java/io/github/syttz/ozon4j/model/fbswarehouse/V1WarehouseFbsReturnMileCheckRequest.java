package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFbsReturnMileCheckRequest {

    /**
     * 国家的代码是ISO 2格式的.
     */
    @JsonProperty("country_code")
    private String countryCode;

    @JsonProperty("first_mile_type")
    private V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum firstMileType;

    /**
     * 这是一个大型商品的标志.
     */
    @JsonProperty("is_kgt")
    private Boolean isKgt;

    /**
     * 仓库标识符.
     */
    @JsonProperty("warehouse_id")
    private Long warehouseId;
}
